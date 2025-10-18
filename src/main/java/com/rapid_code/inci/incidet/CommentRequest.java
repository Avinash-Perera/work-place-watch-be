package com.rapid_code.inci.incidet;

import lombok.Data;

@Data
public class CommentRequest {
    private String content;
    private String authorId;
}
