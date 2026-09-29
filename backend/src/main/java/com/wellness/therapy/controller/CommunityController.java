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
            post.setReplies(new java.util.ArrayList<>());
        }
        if (post.getTags() == null) {
            post.setTags(new java.util.ArrayList<>());
        }
        CommunityPost saved = communityPostRepository.save(post);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/{id}/like")
    public ResponseEntity<Void> likePost(@PathVariable Long id) {
        Optional<CommunityPost> postOpt = communityPostRepository.findById(id);
        if (postOpt.isPresent()) {
            CommunityPost post = postOpt.get();
            post.setUpvotes(post.getUpvotes() + 1);
            communityPostRepository.save(post);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/{id}/reply")
    public ResponseEntity<CommunityPost> replyPost(@PathVariable Long id, @RequestBody java.util.Map<String, String> body) {
        Optional<CommunityPost> postOpt = communityPostRepository.findById(id);
        if (postOpt.isPresent()) {
            CommunityPost post = postOpt.get();
            String replyText = body.get("reply");
            if (replyText != null && !replyText.trim().isEmpty()) {
                if (post.getReplies() == null) {
                    post.setReplies(new java.util.ArrayList<>());
                }
                post.getReplies().add(replyText.trim());
                CommunityPost saved = communityPostRepository.save(post);
                return ResponseEntity.ok(saved);
            }
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.notFound().build();
    }
}
