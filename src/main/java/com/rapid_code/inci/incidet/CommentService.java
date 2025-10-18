package com.rapid_code.inci.incidet;

import java.util.List;

public interface CommentService {

    /**
     * Get all comments for a specific incident.
     * @param incidentId Incident ID.
     * @return List of comments.
     */
    List<IncidentComment> listComments(String incidentId);

    /**
     * Add a new comment to an incident.
     * @param incidentId Incident ID.
     * @param request Comment request payload.
     * @return The created comment entity.
     */
    IncidentComment addComment(String incidentId, CommentRequest request);

    /**
     * Update an existing comment.
     * @param commentId Comment ID.
     * @param request Updated content.
     * @return Updated comment entity.
     */
    IncidentComment updateComment(String commentId, CommentRequest request);

    /**
     * Delete a comment by ID.
     * @param commentId Comment ID.
     */
    void deleteComment(String commentId);
}
