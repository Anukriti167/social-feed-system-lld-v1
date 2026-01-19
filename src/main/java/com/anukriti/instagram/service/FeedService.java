package com.anukriti.instagram.service;

import com.anukriti.instagram.controller.FeedResponse;
import com.anukriti.instagram.model.Post;
import com.anukriti.instagram.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FeedService {
    /**
     * Generates feed for a user.
     * Assumptions:
     * - In-memory data
     * - Chronological feed
     */
    public FeedResponse getFeed(User user, String pageToken, int pageSize){
        // 1️⃣ Fetch posts from followed users
        // (Assume this comes from in-memory storage or repository)
        List<Post> allPosts = new ArrayList<>();

        // 2️⃣ Apply pagination (simplified)
        int start = pageToken == null? 0 : Integer.parseInt(pageToken);
        int end = Math.min(start + pageSize, allPosts.size());

        List<Post> page = allPosts.subList(start, end);

        boolean hasMore = end < allPosts.size();
        String nextToken = hasMore ? String.valueOf(end) : null;

        return new FeedResponse(page, nextToken, hasMore);
    }
}
