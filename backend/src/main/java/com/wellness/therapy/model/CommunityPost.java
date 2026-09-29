package com.wellness.therapy.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "community_posts")
public class CommunityPost {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String author;

    @Column(columnDefinition = "TEXT")
    private String content;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "post_tags", joinColumns = @JoinColumn(name = "post_id"))
    @Column(name = "tag")
    private List<String> tags = new ArrayList<>();

    private int upvotes = 0;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "post_replies", joinColumns = @JoinColumn(name = "post_id"))
    @Column(name = "reply", columnDefinition = "TEXT")
    private List<String> replies = new ArrayList<>();

    // Backward compatibility for frontend using post._id
    public String get_id() {
        return id != null ? id.toString() : null;
    }

    public void set_id(String _id) {
        if (_id != null && !_id.isEmpty()) {
            try {
                this.id = Long.parseLong(_id);
            } catch (Exception ignored) {}
        }
    }
}
