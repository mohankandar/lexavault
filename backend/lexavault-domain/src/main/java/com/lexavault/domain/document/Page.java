package com.lexavault.domain.document;

import java.util.Objects;

/**
 * Represents a single page within a document.
 */
public record Page(int pageNumber, String textContentRef, String layoutRef) {

    public Page {
        if (pageNumber < 1) {
            throw new IllegalArgumentException("Page number must be >= 1, got: " + pageNumber);
        }
        // textContentRef and layoutRef may be null until text is extracted
    }

    public static Page of(int pageNumber) {
        return new Page(pageNumber, null, null);
    }

    public Page withTextContent(String textContentRef) {
        return new Page(pageNumber, textContentRef, layoutRef);
    }

    public Page withLayout(String layoutRef) {
        return new Page(pageNumber, textContentRef, layoutRef);
    }
}
