package com.rapid_code.inci.incidet;

import lombok.Data;

@Data
public class IncidentRequest {
    private String title;
    private String description;
    private String type;
    private String severity;
    private String location;
}
