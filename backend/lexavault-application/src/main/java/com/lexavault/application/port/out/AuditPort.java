package com.lexavault.application.port.out;

import com.lexavault.domain.audit.AuditRecord;

/**
 * Outbound port for publishing audit events.
 * Implemented by infrastructure layer using IDP starter-audit or equivalent.
 */
public interface AuditPort {

    /**
     * Publish an audit record. Audit metadata must not include raw sensitive values.
     */
    void publish(AuditRecord record);
}
