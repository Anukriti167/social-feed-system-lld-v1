package com.anukriti.instagram.model;

import com.anukriti.instagram.exception.UserAlreadyFollowed;
import com.anukriti.instagram.exception.UserDoesntExistException;

import java.util.*;

public class User {
    private final String userId;
    private final Set<String> following = new HashSet<>();

    public User(String userId) {
        this.userId = userId;
    }

    public String getUserId(){
        return userId;
    }

    public void followUser(String userId){
        if(following.contains(userId)){
           throw new UserAlreadyFollowed();
        }
        following.add(userId);
    }

    public void unfollowUser(String userId){
        if(!following.contains(userId)){
            throw new UserDoesntExistException();
        }
        following.remove(userId);
    }

    public void like(Post post){
        post.likeBy(this.userId);
    }

    public void comment(Post post, String text){
        post.commentBy(this.userId, text);
    }
}
