package com.anukriti.instagram.service;

import com.anukriti.instagram.model.Post;
import com.anukriti.instagram.model.User;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class PostService {
    public Post createPost(User user, String content){
        String postId = generatePostId();
        return new Post(postId, user.getUserId(), content);
    }

    public void likePost(User user, Post post){
        user.like(post);
    }

    public void commentOnPost(User user, Post post, String text){
        user.comment(post, text);
    }

    public void viewPost(Post post){
        post.incrementViewCnt();
    }

    private String generatePostId(){
        return UUID.randomUUID().toString();
    }
}
