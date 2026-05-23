package com.wellness.therapy.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;

@Data
@Document(collection = "posts")
public class CommunityPost {
    @Id
    private String _id; // Used _id to map easily with frontend's post._id
    private String author; // Email or name
    private String content;
    private List<String> tags;
    private int upvotes = 0;
    private List<String> replies;
}
