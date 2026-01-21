package com.example.SmartContactManager.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
@Table(name = "Contact")
public class Contact {

    @Id
    @GeneratedValue(strategy= GenerationType.SEQUENCE)
    @Column(name = "column_id")
    private int cid;
    private String name;
    private String nickName;
    @Column(unique = true,name = "Contact_email_id")
    private String emailId;
    @Column(name = "Phone_Number",unique = true)
    private String phoneNo;
    private String image;
    private String work;
    @Column(name = "Description",length = 500)
    private String description;
    @ManyToOne
    private User user;

}
