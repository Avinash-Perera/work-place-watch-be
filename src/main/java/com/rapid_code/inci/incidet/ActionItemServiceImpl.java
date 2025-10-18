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
public class ActionItemServiceImpl implements ActionItemService {

    private final ActionItemRepository actionItemRepository;
    private final IncidentRepository incidentRepository;
    private final UserRepository userRepository;

    @Override
    public List<IncidentActionItem> listActionItems(String incidentId) {
        return incidentRepository.findById(incidentId)
                .orElseThrow(() -> new RuntimeException("Incident not found"))
                .getActionItems();
    }

    @Override
    public IncidentActionItem addActionItem(String incidentId, ActionItemRequest req) {
        Incident incident = incidentRepository.findById(incidentId)
                .orElseThrow(() -> new RuntimeException("Incident not found"));
        User assignedTo = userRepository.findById(req.getAssignedToId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        User createdBy = userRepository.findById(req.getCreatedById())
                .orElseThrow(() -> new RuntimeException("User not found"));

        IncidentActionItem item = IncidentActionItem.builder()
                .incident(incident)
                .description(req.getDescription())
                .assignedTo(assignedTo)
                .createdBy(createdBy)
                .notes(req.getNotes())
                .status(req.getStatus())
                .dueDate(req.getDueDate())
                .createdAt(LocalDateTime.now())
                .build();

        return actionItemRepository.save(item);
    }

    @Override
    public IncidentActionItem updateActionItem(String id, ActionItemRequest req) {
        IncidentActionItem item = actionItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ActionItem not found"));
        item.setDescription(req.getDescription());
        item.setNotes(req.getNotes());
        item.setStatus(req.getStatus());
        item.setDueDate(req.getDueDate());
        return actionItemRepository.save(item);
    }

    @Override
    public void deleteActionItem(String id) {
        actionItemRepository.deleteById(id);
    }
}
