//package com.manoj.Backend.controller;
//
//import com.manoj.Backend.Entity.JobApplication;
//import com.manoj.Backend.Repository.JobRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.File;
//import java.io.IOException;
//
//@RestController
//@RequestMapping("/api")
//public class JobApplicationController {
//
//    @Autowired
//    private JobRepository jobRepository;
//
//    @PostMapping("/details")
//    public ResponseEntity<String> submitApplication(
//            @RequestParam String firstName,
//            @RequestParam String lastName,
//            @RequestParam String email,
//            @RequestParam String dob,
//            @RequestParam String gender,
//            @RequestParam String phone,
//            @RequestParam String city,
//            @RequestParam String state,
//            @RequestParam String pincode,
//            @RequestParam String address,
//            @RequestParam String college,
//            @RequestParam String degree,
//            @RequestParam String specialization,
//            @RequestParam String branch,
//            @RequestParam String percentage,
//            @RequestParam String startDate,
//            @RequestParam String endDate,
//            @RequestParam String diplomaPercentage,
//            @RequestParam String diplomaPassout,
//            @RequestParam String tenthPercentage,
//            @RequestParam String tenthPassout,
//            @RequestParam String backlog,
//            @RequestParam MultipartFile resume
//    ) throws IOException {
//
//        // Save file locally
//        String uploadDir = "uploads/";
//        File directory = new File(uploadDir);
//        if (!directory.exists()) directory.mkdirs();
//        String filePath = uploadDir + resume.getOriginalFilename();
//        resume.transferTo(new File(filePath));
//
//        // Create entity
//        JobApplication application = new JobApplication();
//        application.setFirstName(firstName);
//        application.setLastName(lastName);
//        application.setEmail(email);
//        application.setDob(dob);
//        application.setGender(gender);
//        application.setPhone(phone);
//        application.setCity(city);
//        application.setState(state);
//        application.setPincode(pincode);
//        application.setAddress(address);
//        application.setCollege(college);
//        application.setDegree(degree);
//        application.setSpecialization(specialization);
//        application.setBranch(branch);
//        application.setPercentage(percentage);
//        application.setStartDate(startDate);
//        application.setEndDate(endDate);
//        application.setDiplomaPercentage(diplomaPercentage);
//        application.setDiplomaPassout(diplomaPassout);
//        application.setTenthPercentage(tenthPercentage);
//        application.setTenthPassout(tenthPassout);
//        application.setBacklog(backlog);
//        application.setResume(filePath);
//
//        // Save to DB
//        jobRepository.save(application);
//
//        return ResponseEntity.ok("Job Application Submitted Successfully");
//    }
//
//}


package com.manoj.Backend.controller;

import com.manoj.Backend.Entity.JobApplication;
import com.manoj.Backend.Repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RestController
@RequestMapping("/api")
public class JobApplicationController {

    @Autowired
    private JobRepository jobRepository;

    @PostMapping("/details")
    public ResponseEntity<String> submitApplication(
            @ModelAttribute JobApplication application,
            @RequestParam("resume") MultipartFile resume
    ) throws IOException {

        // Save resume locally
        String uploadDir = "uploads/";
        File directory = new File(uploadDir);
        if (!directory.exists()) directory.mkdirs();

        String filePath = uploadDir + resume.getOriginalFilename();
        resume.transferTo(new File(filePath));
        application.setResume(filePath);

        // Save application to DB
        jobRepository.save(application);

        return ResponseEntity.ok("Job Application Submitted Successfully");
    }
}

