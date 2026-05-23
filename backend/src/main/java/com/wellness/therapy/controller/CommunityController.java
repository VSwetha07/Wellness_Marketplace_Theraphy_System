package com.wellness.therapy.controller;

import com.wellness.therapy.model.CommunityPost;
import com.wellness.therapy.repository.CommunityPostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/community/posts")
@CrossOrigin(origins = "*")
public class CommunityController {

    @Autowired
    private CommunityPostRepository communityPostRepository;

    @GetMapping
    public ResponseEntity<List<CommunityPost>> getAllPosts() {
        return ResponseEntity.ok(communityPostRepository.findAllByOrderByUpvotesDesc());
    }

    @PostMapping
    public ResponseEntity<CommunityPost> createPost(@RequestBody CommunityPost post) {
        if (post.getReplies() == null) {
            post.setReplies(List.of());
        }
        CommunityPost saved = communityPostRepository.save(post);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/{id}/like")
    public ResponseEntity<Void> likePost(@PathVariable String id) {
        Optional<CommunityPost> postOpt = communityPostRepository.findById(id);
        if (postOpt.isPresent()) {
            CommunityPost post = postOpt.get();
            post.setUpvotes(post.getUpvotes() + 1);
            communityPostRepository.save(post);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
