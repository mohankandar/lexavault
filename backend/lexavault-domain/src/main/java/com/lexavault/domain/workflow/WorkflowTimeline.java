package com.lexavault.domain.workflow;

import com.lexavault.domain.shared.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Records state transitions for a package or document.
 */
public class WorkflowTimeline {

    private final TenantId tenantId;
    private final PackageId packageId;
    private final DocumentId documentId; // nullable if package-level
    private final List<TimelineEntry> entries;

    public WorkflowTimeline(TenantId tenantId, PackageId packageId, DocumentId documentId) {
        this.tenantId = Objects.requireNonNull(tenantId);
        this.packageId = Objects.requireNonNull(packageId);
        this.documentId = documentId; // may be null for package-level
        this.entries = new ArrayList<>();
    }

    public void record(TimelineEntry entry) {
        Objects.requireNonNull(entry);
        entries.add(entry);
    }

    public List<TimelineEntry> getEntries() {
        return Collections.unmodifiableList(entries);
    }

    public TenantId getTenantId() { return tenantId; }
    public PackageId getPackageId() { return packageId; }
    public DocumentId getDocumentId() { return documentId; }
}
