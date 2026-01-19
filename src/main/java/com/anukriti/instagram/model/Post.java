package com.anukriti.instagram.model;

import com.anukriti.instagram.exception.UserAlreadyLiked;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Post {
    private final String postId;
    private final String userId;
    private final String content;

    private Set<String> likedUserIds = new HashSet<>();
    private List<Comment> comments = new ArrayList<>();
    private int viewCnt;

    public Post(String postId, String userId, String content) {
        this.postId = postId;
        this.userId = userId;
        this.content = content;
    }

    public Set<String> getLikes(){
        return likedUserIds;
    }

    public List<Comment> getComments(){
        return comments;
    }

    public int getViewCnt(){
        return viewCnt;
    }

    public void incrementViewCnt(){
        viewCnt++;
    }

    public void likeBy(String userId) {
        if(likedUserIds.contains(userId)){
            throw new UserAlreadyLiked();
        }
        likedUserIds.add(userId);
    }

    public void commentBy(String userId, String text) {
        comments.add(new Comment(userId, text));
    }
}
