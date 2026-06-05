package com.lexavault.domain.finding;

/**
 * Location of a finding within a document (page, coordinates, text offset).
 */
public record FindingLocation(int pageNumber, Integer startOffset, Integer endOffset,
                              Double x, Double y, Double width, Double height) {

    public FindingLocation {
        if (pageNumber < 1) {
            throw new IllegalArgumentException("Page number must be >= 1, got: " + pageNumber);
        }
        if (startOffset != null && startOffset < 0) {
            throw new IllegalArgumentException("Start offset must be non-negative, got: " + startOffset);
        }
        if (endOffset != null && endOffset < 0) {
            throw new IllegalArgumentException("End offset must be non-negative, got: " + endOffset);
        }
        if (startOffset != null && endOffset != null && endOffset < startOffset) {
            throw new IllegalArgumentException("End offset (%d) must be >= start offset (%d)".formatted(endOffset, startOffset));
        }
        if (x != null && x < 0) {
            throw new IllegalArgumentException("X coordinate must be non-negative, got: " + x);
        }
        if (y != null && y < 0) {
            throw new IllegalArgumentException("Y coordinate must be non-negative, got: " + y);
        }
        if (width != null && width <= 0) {
            throw new IllegalArgumentException("Width must be positive, got: " + width);
        }
        if (height != null && height <= 0) {
            throw new IllegalArgumentException("Height must be positive, got: " + height);
        }
    }

    public static FindingLocation ofPage(int pageNumber) {
        return new FindingLocation(pageNumber, null, null, null, null, null, null);
    }

    public static FindingLocation ofTextRange(int pageNumber, int startOffset, int endOffset) {
        return new FindingLocation(pageNumber, startOffset, endOffset, null, null, null, null);
    }

    public static FindingLocation ofCoordinates(int pageNumber, double x, double y, double width, double height) {
        return new FindingLocation(pageNumber, null, null, x, y, width, height);
    }

    public boolean hasCoordinates() {
        return x != null && y != null && width != null && height != null;
    }

    public boolean hasTextRange() {
        return startOffset != null && endOffset != null;
    }
}
