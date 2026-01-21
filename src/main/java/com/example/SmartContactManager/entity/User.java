package com.example.SmartContactManager.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@Entity

@Table(name = "USER")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id;
    @Column(name = "Name")
    private String name;
    @Column(name = "Email_ID", unique = true)
    private String emailId;
    private String password;
    private String role;
    private String imageURL;
    private Boolean enabled;
    @Column(length = 500,name = "About")
    private String about;

    @OneToMany(cascade = CascadeType.ALL,fetch = FetchType.LAZY ,mappedBy = "user")
    private List<Contact> contacts =new ArrayList<>();


}
