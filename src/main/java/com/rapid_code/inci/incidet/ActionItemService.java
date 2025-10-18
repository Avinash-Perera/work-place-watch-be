package com.rapid_code.inci.incidet;

import java.util.List;

public interface ActionItemService {

    /**
     * List all action items for a given incident.
     * @param incidentId Incident ID.
     * @return List of action items.
     */
    List<IncidentActionItem> listActionItems(String incidentId);

    /**
     * Add a new action item to an incident.
     * @param incidentId Incident ID.
     * @param request Action item payload.
     * @return Created action item entity.
     */
    IncidentActionItem addActionItem(String incidentId, ActionItemRequest request);

    /**
     * Update an existing action item.
     * @param actionItemId Action Item ID.
     * @param request Updated action item data.
     * @return Updated action item entity.
     */
    IncidentActionItem updateActionItem(String actionItemId, ActionItemRequest request);

    /**
     * Delete an action item by ID.
     * @param actionItemId Action Item ID.
     */
    void deleteActionItem(String actionItemId);
}