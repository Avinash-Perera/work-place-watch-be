package com.rapid_code.inci.incidet;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("${app.api.version}/incidents")
@RequiredArgsConstructor
public class IncidentController {

    private final IncidentService incidentService;
    private final CommentService commentService;
    private final ActionItemService actionItemService;
    private final EvidenceService evidenceService;
    private final AuditLogService auditLogService;

    // INCIDENT CRUD -----------------------------------------
    @GetMapping
    public ResponseEntity<List<IncidentResponse>> getAll(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String severity,
            @RequestParam(required = false) String status) {
        return ResponseEntity.ok(incidentService.getAllIncidentsFiltered(type, severity, status));
    }

    @GetMapping("/{id}")
    public ResponseEntity<IncidentResponse> getById(@PathVariable String id) {
        return ResponseEntity.ok(incidentService.getIncidentById(id));
    }

    @PostMapping
    public ResponseEntity<IncidentResponse> create(
            @RequestBody IncidentRequest request,
            @RequestParam String reporterId) {
        return ResponseEntity.ok(incidentService.createIncident(request, reporterId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<IncidentResponse> update(
            @PathVariable String id,
            @RequestBody IncidentRequest request) {
        return ResponseEntity.ok(incidentService.updateIncident(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        incidentService.deleteIncident(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<IncidentResponse> updateStatus(
            @PathVariable String id,
            @RequestBody UpdateStatusRequest request) {
        return ResponseEntity.ok(incidentService.updateIncidentStatus(id, request.getStatus()));
    }

    // COMMENTS ----------------------------------------------
    @GetMapping("/{id}/comments")
    public ResponseEntity<List<IncidentComment>> listComments(@PathVariable String id) {
        return ResponseEntity.ok(commentService.listComments(id));
    }

    @PostMapping("/{id}/comments")
    public ResponseEntity<IncidentComment> addComment(@PathVariable String id,
                                                      @RequestBody CommentRequest req) {
        return ResponseEntity.ok(commentService.addComment(id, req));
    }

    @PutMapping("/comments/{commentId}")
    public ResponseEntity<IncidentComment> updateComment(@PathVariable String commentId,
                                                         @RequestBody CommentRequest req) {
        return ResponseEntity.ok(commentService.updateComment(commentId, req));
    }

    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<Void> deleteComment(@PathVariable String commentId) {
        commentService.deleteComment(commentId);
        return ResponseEntity.noContent().build();
    }

    // ACTION ITEMS ------------------------------------------
    @GetMapping("/{id}/action-items")
    public ResponseEntity<List<IncidentActionItem>> listActions(@PathVariable String id) {
        return ResponseEntity.ok(actionItemService.listActionItems(id));
    }

    @PostMapping("/{id}/action-items")
    public ResponseEntity<IncidentActionItem> addAction(@PathVariable String id,
                                                        @RequestBody ActionItemRequest req) {
        return ResponseEntity.ok(actionItemService.addActionItem(id, req));
    }

    @PutMapping("/action-items/{id}")
    public ResponseEntity<IncidentActionItem> updateAction(@PathVariable String id,
                                                           @RequestBody ActionItemRequest req) {
        return ResponseEntity.ok(actionItemService.updateActionItem(id, req));
    }

    @DeleteMapping("/action-items/{id}")
    public ResponseEntity<Void> deleteAction(@PathVariable String id) {
        actionItemService.deleteActionItem(id);
        return ResponseEntity.noContent().build();
    }

    // EVIDENCE ----------------------------------------------
    @GetMapping("/{id}/evidence")
    public ResponseEntity<List<EvidenceFile>> listEvidence(@PathVariable String id) {
        return ResponseEntity.ok(evidenceService.listEvidence(id));
    }

    @PostMapping("/{id}/evidence")
    public ResponseEntity<EvidenceFile> addEvidence(@PathVariable String id,
                                                    @RequestBody EvidenceFileRequest req) {
        return ResponseEntity.ok(evidenceService.addEvidence(id, req));
    }

    @DeleteMapping("/evidence/{evidenceId}")
    public ResponseEntity<Void> deleteEvidence(@PathVariable String evidenceId) {
        evidenceService.deleteEvidence(evidenceId);
        return ResponseEntity.noContent().build();
    }

    // AUDIT LOG ---------------------------------------------
    @GetMapping("/{id}/audit-log")
    public ResponseEntity<List<AuditLogEntry>> listLogs(@PathVariable String id) {
        return ResponseEntity.ok(auditLogService.listLogs(id));
    }
}