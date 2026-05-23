package com.wellness.therapy.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "profiles")
public class Profile {
    @Id
    private String id;
    private String userEmail;
    private String firstName;
    private String lastName;
    private String headline;
    private String location;
    private String website;
    private String instagram;
    private String aboutMe;
}
