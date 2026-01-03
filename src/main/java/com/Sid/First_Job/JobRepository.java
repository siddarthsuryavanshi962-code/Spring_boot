package com.Sid.First_Job;

import com.Sid.First_Job.Job.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobRepository extends JpaRepository<Job, Integer> {
    // No code needed here
    // save(), findAll(), findById(), deleteById() are auto provided
}
