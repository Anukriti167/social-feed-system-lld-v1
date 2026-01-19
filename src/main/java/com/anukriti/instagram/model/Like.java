package com.anukriti.instagram.model;

import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

public class Like {
    private final String userId;
    private final LocalDateTime timestamp;

    public Like(String userId) {
        this.userId = userId;
        this.timestamp = LocalDateTime.now();
    }
}
