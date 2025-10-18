package com.rapid_code.inci.incidet;

import lombok.Data;

@Data
public class EvidenceFileRequest {
    private String filename;
    private String originalName;
    private String mimeType;
    private Long size;
    private String url;
    private String uploadedById;
}