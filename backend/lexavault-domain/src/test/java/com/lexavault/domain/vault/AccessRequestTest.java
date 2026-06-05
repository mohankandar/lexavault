package com.lexavault.domain.vault;

import com.lexavault.domain.shared.*;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.assertj.core.api.Assertions.*;

class AccessRequestTest {

    private static final TenantId TENANT = TenantId.generate();
    private static final ActorId REQUESTER = ActorId.of("user-1");
    private static final ActorId APPROVER = ActorId.of("admin-1");
    private static final ArtifactId ARTIFACT = ArtifactId.generate();

    @Test
    void create_hasRequestedStatus() {
        var request = AccessRequest.create(TENANT, REQUESTER, ARTIFACT, "Legal review needed");

        assertThat(request.getStatus()).isEqualTo(AccessRequestStatus.REQUESTED);
        assertThat(request.isActive()).isFalse();
    }

    @Test
    void approve_setsExpirationAndStatus() {
        var request = AccessRequest.create(TENANT, REQUESTER, ARTIFACT, "Legal review");

        request.approve(APPROVER, Duration.ofHours(24));

        assertThat(request.getStatus()).isEqualTo(AccessRequestStatus.APPROVED);
        assertThat(request.isActive()).isTrue();
        assertThat(request.getExpiresAt()).isPresent();
        assertThat(request.getDecidedBy()).hasValue(APPROVER);
    }

    @Test
    void deny_setsStatusAndReason() {
        var request = AccessRequest.create(TENANT, REQUESTER, ARTIFACT, "Want to see original");

        request.deny(APPROVER, "Not authorized for this document type");

        assertThat(request.getStatus()).isEqualTo(AccessRequestStatus.DENIED);
        assertThat(request.getDenialReason()).hasValue("Not authorized for this document type");
        assertThat(request.isActive()).isFalse();
    }

    @Test
    void cannotApprove_alreadyDenied() {
        var request = AccessRequest.create(TENANT, REQUESTER, ARTIFACT, "Justification");
        request.deny(APPROVER, "no");

        assertThatThrownBy(() -> request.approve(APPROVER, Duration.ofHours(1)))
                .isInstanceOf(DomainException.class)
                .hasMessageContaining("DENIED");
    }

    @Test
    void expire_onlyAllowedForApproved() {
        var request = AccessRequest.create(TENANT, REQUESTER, ARTIFACT, "Justification");

        assertThatThrownBy(() -> request.expire())
                .isInstanceOf(DomainException.class)
                .hasMessageContaining("APPROVED");
    }

    @Test
    void expire_changesStatus() {
        var request = AccessRequest.create(TENANT, REQUESTER, ARTIFACT, "Justification");
        request.approve(APPROVER, Duration.ofHours(1));

        request.expire();

        assertThat(request.getStatus()).isEqualTo(AccessRequestStatus.EXPIRED);
        assertThat(request.isActive()).isFalse();
    }
}
