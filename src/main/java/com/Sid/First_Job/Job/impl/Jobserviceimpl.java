package com.Sid.First_Job.Job.impl;

import com.Sid.First_Job.Job.Job;
import com.Sid.First_Job.Job.Jobsevice;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
@Service
public class Jobserviceimpl implements Jobsevice {



    private List<Job> jobs = new ArrayList<>();


    public Job getById(Integer id) {
        for (Job jb : jobs) {
            if (jb.getId() == id) {
                return jb;
            }
        }
        return null;
    }

    @Override

    public List<Job> Findall() {
        return jobs;
    }


    public void addjob(Job job) {
        jobs.add(job);

    }

    public String deletbyid(Integer id) {
        Iterator<Job> jb = jobs.iterator();
        while (jb.hasNext()) {
            Job s = jb.next();
            if (s.getId() == id) {
                jobs.remove(s);
            }
        }
        return "Succesfull";

    }


    public String update(Integer id, Job jb) {
        Iterator<Job> b = jobs.iterator();
        while (b.hasNext()) {
            Job s = b.next();
            if (s.getId() == id) {
                s.setId(id);
                s.setTitle(jb.getTitle());
                s.setLow(jb.getLow());
                s.setHigh(jb.getHigh());
                s.setJobless(jb.getJobless());
                s.setLocation(jb.getLocation());
            }
        }
        return "Updated";
    }
}
