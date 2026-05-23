package com.wellness.therapy.repository;

import com.wellness.therapy.model.CommunityPost;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface CommunityPostRepository extends MongoRepository<CommunityPost, String> {
    List<CommunityPost> findAllByOrderByUpvotesDesc();
}
