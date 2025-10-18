package com.rapid_code.inci.incidet;

import com.rapid_code.inci.user.User;
import com.rapid_code.inci.user.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EvidenceServiceImpl implements EvidenceService {

    private final EvidenceFileRepository evidenceRepository;
    private final IncidentRepository incidentRepository;
    private final UserRepository userRepository;

    @Override
    public List<EvidenceFile> listEvidence(String incidentId) {
        return incidentRepository.findById(incidentId)
                .orElseThrow(() -> new RuntimeException("Incident not found"))
                .getEvidenceFiles();
    }

    @Override
    public EvidenceFile addEvidence(String incidentId, EvidenceFileRequest req) {
        Incident incident = incidentRepository.findById(incidentId)
                .orElseThrow(() -> new RuntimeException("Incident not found"));
        User uploader = userRepository.findById(req.getUploadedById())
                .orElseThrow(() -> new RuntimeException("User not found"));

        EvidenceFile evidence = EvidenceFile.builder()
                .incident(incident)
                .filename(req.getFilename())
                .originalName(req.getOriginalName())
                .mimeType(req.getMimeType())
                .size(req.getSize())
                .url(req.getUrl())
                .uploadedBy(uploader)
                .uploadedAt(LocalDateTime.now())
                .build();

        return evidenceRepository.save(evidence);
    }

    @Override
    public void deleteEvidence(String evidenceId) {
        evidenceRepository.deleteById(evidenceId);
    }
}
