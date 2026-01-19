package com.anukriti.instagram.controller;

import com.anukriti.instagram.model.Post;
import lombok.Getter;

import java.util.List;

@Getter
public class FeedResponse {
    private final List<Post> posts;
    private final String nextPageToken;
    private final boolean hasMore;

    public FeedResponse(List<Post> posts, String nextPageToken, boolean hasMore) {
        this.posts = posts;
        this.nextPageToken = nextPageToken;
        this.hasMore = hasMore;
    }
}
