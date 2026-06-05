package com.lexavault.domain.policy;

import com.lexavault.domain.shared.*;

import java.time.Instant;
import java.util.*;

/**
 * Tenant policy aggregate managing versioned policy rules.
 */
public class Policy {

    private final PolicyId id;
    private final TenantId tenantId;
    private final String name;
    private final List<PolicyVersion> versions;

    private Policy(PolicyId id, TenantId tenantId, String name) {
        this.id = Objects.requireNonNull(id);
        this.tenantId = Objects.requireNonNull(tenantId);
        this.name = Objects.requireNonNull(name);
        this.versions = new ArrayList<>();
    }

    public static Policy create(TenantId tenantId, String name) {
        return new Policy(PolicyId.generate(), tenantId, name);
    }

    public static Policy reconstitute(PolicyId id, TenantId tenantId, String name,
                                      List<PolicyVersion> versions) {
        var policy = new Policy(id, tenantId, name);
        policy.versions.addAll(versions);
        return policy;
    }

    public PolicyVersion createVersion(List<PolicyRule> rules, ActorId author) {
        int nextVersion = versions.size() + 1;
        var version = new PolicyVersion(
                PolicyVersionId.generate(), nextVersion, rules, author, Instant.now(), false);
        versions.add(version);
        return version;
    }

    public void activateVersion(PolicyVersionId versionId, ActorId activatedBy) {
        // Deactivate current active
        versions.stream().filter(PolicyVersion::isActive).forEach(PolicyVersion::deactivate);
        // Activate requested
        var target = versions.stream()
                .filter(v -> v.getId().equals(versionId))
                .findFirst()
                .orElseThrow(() -> new DomainException("Policy version not found: " + versionId));
        target.activate();
    }

    public Optional<PolicyVersion> getActiveVersion() {
        return versions.stream().filter(PolicyVersion::isActive).findFirst();
    }

    public List<PolicyVersion> getVersionHistory() {
        return Collections.unmodifiableList(versions);
    }

    public PolicyId getId() { return id; }
    public TenantId getTenantId() { return tenantId; }
    public String getName() { return name; }
}
