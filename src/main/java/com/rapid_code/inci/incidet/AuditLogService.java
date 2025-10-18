package com.rapid_code.inci.incidet;

import java.util.List;

public interface AuditLogService {

    /**
     * List all audit logs for a given incident.
     * @param incidentId Incident ID.
     * @return List of audit log entries.
     */
    List<AuditLogEntry> listLogs(String incidentId);

    /**
     * Add a new audit log entry to an incident.
     * @param incidentId Incident ID.
     * @param action The action type (e.g. INCIDENT_CREATED, COMMENT_ADDED).
     * @param details Detailed message describing the action.
     * @param performerId The user ID who performed the action.
     */
    void addLog(String incidentId, String action, String details, String performerId);
}
