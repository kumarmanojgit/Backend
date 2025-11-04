package com.manoj.Backend.Repository;

import com.manoj.Backend.Entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<JobApplication,Long> {
}
