package com.lexavault.domain.event;

import com.lexavault.domain.shared.*;

import java.time.Instant;

/**
 * Document-related domain events.
 */
public final class DocumentEvents {

    private DocumentEvents() {}

    public record DocumentUploaded(TenantId tenantId, PackageId packageId, DocumentId documentId, CorrelationId correlationId, Instant occurredAt) implements DomainEvent {
        @Override public String eventType() { return "DocumentUploaded"; }
    }

    public record OriginalArtifactStored(TenantId tenantId, DocumentId documentId, ArtifactId artifactId, CorrelationId correlationId, Instant occurredAt) implements DomainEvent {
        @Override public String eventType() { return "OriginalArtifactStored"; }
    }

    public record TextExtractionCompleted(TenantId tenantId, DocumentId documentId, CorrelationId correlationId, Instant occurredAt) implements DomainEvent {
        @Override public String eventType() { return "TextExtractionCompleted"; }
    }

    public record TextExtractionFailed(TenantId tenantId, DocumentId documentId, String reason, CorrelationId correlationId, Instant occurredAt) implements DomainEvent {
        @Override public String eventType() { return "TextExtractionFailed"; }
    }

    public record DetectionCompleted(TenantId tenantId, DocumentId documentId, int findingCount, CorrelationId correlationId, Instant occurredAt) implements DomainEvent {
        @Override public String eventType() { return "DetectionCompleted"; }
    }

    public record PolicyEvaluated(TenantId tenantId, DocumentId documentId, PolicyVersionId policyVersionId, CorrelationId correlationId, Instant occurredAt) implements DomainEvent {
        @Override public String eventType() { return "PolicyEvaluated"; }
    }

    public record RedactionCompleted(TenantId tenantId, DocumentId documentId, ArtifactId redactedArtifactId, CorrelationId correlationId, Instant occurredAt) implements DomainEvent {
        @Override public String eventType() { return "RedactionCompleted"; }
    }

    public record RedactionFailed(TenantId tenantId, DocumentId documentId, String reason, CorrelationId correlationId, Instant occurredAt) implements DomainEvent {
        @Override public String eventType() { return "RedactionFailed"; }
    }

    public record ReviewRequired(TenantId tenantId, DocumentId documentId, String reason, CorrelationId correlationId, Instant occurredAt) implements DomainEvent {
        @Override public String eventType() { return "ReviewRequired"; }
    }

    public record ReviewCompleted(TenantId tenantId, DocumentId documentId, ReviewTaskId reviewTaskId, CorrelationId correlationId, Instant occurredAt) implements DomainEvent {
        @Override public String eventType() { return "ReviewCompleted"; }
    }

    public record VaultRegistered(TenantId tenantId, DocumentId documentId, ArtifactId artifactId, CorrelationId correlationId, Instant occurredAt) implements DomainEvent {
        @Override public String eventType() { return "VaultRegistered"; }
    }

    public record ReadyForAccess(TenantId tenantId, DocumentId documentId, CorrelationId correlationId, Instant occurredAt) implements DomainEvent {
        @Override public String eventType() { return "ReadyForAccess"; }
    }

    public record ArtifactAccessed(TenantId tenantId, DocumentId documentId, ArtifactId artifactId, ActorId actor, CorrelationId correlationId, Instant occurredAt) implements DomainEvent {
        @Override public String eventType() { return "ArtifactAccessed"; }
    }
}
