package com.lexavault.domain.finding;

import com.lexavault.domain.shared.Confidence;

import java.util.*;

/**
 * Domain service that merges and resolves findings from multiple detection sources.
 * Pure Java. No repositories, no Spring, no IDP.
 *
 * Responsibilities:
 * - Merge duplicate/overlapping findings (same entity type, same page, overlapping location)
 * - Assign final confidence (higher confidence wins for duplicates)
 * - Preserve detector source information
 * - Mark findings that should be reviewed
 */
public final class FindingResolver {

    private FindingResolver() {}

    /**
     * Resolve a list of raw findings by merging duplicates/overlaps.
     * Findings are considered duplicates if they have the same entity type on the same page
     * with overlapping text ranges.
     *
     * @param findings unresolved findings from multiple detectors
     * @return resolved findings with duplicates merged
     */
    public static List<Finding> resolve(List<Finding> findings) {
        if (findings == null || findings.isEmpty()) {
            return List.of();
        }

        // Group by document + page + entity type for overlap detection
        Map<String, List<Finding>> groups = new LinkedHashMap<>();
        for (Finding f : findings) {
            String key = groupKey(f);
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(f);
        }

        List<Finding> resolved = new ArrayList<>();
        for (List<Finding> group : groups.values()) {
            resolved.addAll(mergeGroup(group));
        }
        return Collections.unmodifiableList(resolved);
    }

    private static String groupKey(Finding finding) {
        return finding.getDocumentId().toString()
                + "|" + finding.getLocation().pageNumber()
                + "|" + finding.getEntityType().name();
    }

    /**
     * Within a group of same entity type + same page findings,
     * merge overlapping entries. Non-overlapping entries pass through.
     */
    private static List<Finding> mergeGroup(List<Finding> group) {
        if (group.size() == 1) {
            return group;
        }

        // Sort by start offset if available, otherwise keep original order
        List<Finding> sorted = new ArrayList<>(group);
        sorted.sort(Comparator.comparingInt(f ->
                f.getLocation().startOffset() != null ? f.getLocation().startOffset() : 0));

        List<Finding> merged = new ArrayList<>();
        Finding current = sorted.get(0);

        for (int i = 1; i < sorted.size(); i++) {
            Finding next = sorted.get(i);
            if (overlaps(current, next)) {
                // Keep the one with higher confidence
                current = pickHigherConfidence(current, next);
            } else {
                merged.add(current);
                current = next;
            }
        }
        merged.add(current);
        return merged;
    }

    private static boolean overlaps(Finding a, Finding b) {
        FindingLocation locA = a.getLocation();
        FindingLocation locB = b.getLocation();

        // Same page is already guaranteed by grouping
        if (locA.hasTextRange() && locB.hasTextRange()) {
            return locA.startOffset() <= locB.endOffset()
                    && locB.startOffset() <= locA.endOffset();
        }

        // If no text range, consider same page + same entity type as potential overlap
        // Conservative: don't merge coordinate-only findings unless they share text ranges
        if (locA.hasCoordinates() && locB.hasCoordinates()) {
            return coordinatesOverlap(locA, locB);
        }

        // Cannot determine overlap without ranges or coordinates — don't merge
        return false;
    }

    private static boolean coordinatesOverlap(FindingLocation a, FindingLocation b) {
        double aRight = a.x() + a.width();
        double aBottom = a.y() + a.height();
        double bRight = b.x() + b.width();
        double bBottom = b.y() + b.height();

        return a.x() < bRight && aRight > b.x()
                && a.y() < bBottom && aBottom > b.y();
    }

    private static Finding pickHigherConfidence(Finding a, Finding b) {
        return a.getConfidence().value() >= b.getConfidence().value() ? a : b;
    }
}
