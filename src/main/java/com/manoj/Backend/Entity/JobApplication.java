package com.manoj.Backend.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "job_application")
public class JobApplication {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "First_Name")
    private String firstName;

    private  String lastName;
    private String email;
    private String dob;
    private String gender;
    private String phone;
    private String city;
    private String state;
    private String pincode;
    private String address;
    private String college;
    private String degree;
    private String specialization;
    private String branch;
    private String percentage;
    private String startDate;
    private String endDate;
    private String diplomaPercentage;
    private String diplomaPassout;
    private String tenthPercentage;
    private String tenthPassout;
    private String backlog;
    private String resume;


}
