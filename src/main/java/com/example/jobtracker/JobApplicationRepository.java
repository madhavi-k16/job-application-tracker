package com.example.jobtracker;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
public interface JobApplicationRepository 
          extends JpaRepository<JobApplication, Long> {
	List<JobApplication> findByStatus(String status);
}   // saves to and read from mysql
