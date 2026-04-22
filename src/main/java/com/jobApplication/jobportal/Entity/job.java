package com.jobApplication.jobportal.Entity;


import jakarta.persistence.*;

@Entity
public class job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String location;
    private Double salary;

    private Long createdBy;
}