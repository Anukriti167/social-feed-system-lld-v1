package com.anukriti.instagram.controller;

import com.anukriti.instagram.model.User;
import com.anukriti.instagram.service.FeedService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/feed")
public class FeedController {
    private final FeedService feedService;

    public FeedController(FeedService feedService) {
        this.feedService = feedService;
    }

    @GetMapping
    public FeedResponse getFeed(@RequestParam(required = false) String pageToken,
                                @RequestParam(defaultValue = "10") int pageSize){
        User user = null;
        return feedService.getFeed(user, pageToken, pageSize);
    }
}
