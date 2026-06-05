package com.lexavault.application.shared;

import java.util.List;
import java.util.Objects;

/**
 * Framework-neutral paging result container.
 */
public record PageResult<T>(
        List<T> content,
        int page,
        int pageSize,
        long totalElements,
        int totalPages
) {
    public PageResult {
        Objects.requireNonNull(content);
    }

    public static <T> PageResult<T> of(List<T> content, int page, int pageSize, long totalElements) {
        int totalPages = (int) Math.ceil((double) totalElements / pageSize);
        return new PageResult<>(List.copyOf(content), page, pageSize, totalElements, totalPages);
    }

    public static <T> PageResult<T> empty(int page, int pageSize) {
        return new PageResult<>(List.of(), page, pageSize, 0, 0);
    }

    public boolean hasNext() {
        return page < totalPages - 1;
    }
}
