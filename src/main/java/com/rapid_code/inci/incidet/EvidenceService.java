package com.rapid_code.inci.incidet;

import java.util.List;

public interface EvidenceService {

    /**
     * List all evidence files for a given incident.
     * @param incidentId Incident ID.
     * @return List of evidence files.
     */
    List<EvidenceFile> listEvidence(String incidentId);

    /**
     * Upload a new evidence file for an incident.
     * @param incidentId Incident ID.
     * @param request Evidence file request payload.
     * @return Created evidence file entity.
     */
    EvidenceFile addEvidence(String incidentId, EvidenceFileRequest request);

    /**
     * Delete an evidence file by ID.
     * @param evidenceId Evidence ID.
     */
    void deleteEvidence(String evidenceId);
}
