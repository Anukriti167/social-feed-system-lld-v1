package com.anukriti.instagram.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Comment {
    private final String commentId;
    private final String userId;
    private final String text;
    private final LocalDateTime timestamp;


    public Comment(String userId, String text) {
        this.commentId = String.valueOf(UUID.randomUUID());
        this.userId = userId;
        this.text = text;
        this.timestamp = LocalDateTime.now();
    }
}
