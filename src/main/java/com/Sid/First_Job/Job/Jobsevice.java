package com.Sid.First_Job.Job;

import java.util.List;

public interface Jobsevice {

    //add methood to add job and get job
    List<Job> Findall();
    void addjob(Job job);
}
