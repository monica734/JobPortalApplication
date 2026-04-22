package com.jobApplication.jobportal.Entity;


import jakarta.persistence.*;

@Entity
public class application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long jobId;
    private String status;
}