package com.Sid.First_Job.Job;

import com.Sid.First_Job.Job.impl.Jobserviceimpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
@RestController
@RequestMapping("/jobs")
public class JobController {
    final Jobserviceimpl service;
    public JobController(Jobserviceimpl service){
        this.service = service;
    }

    Job job;
    @Autowired
    Jobserviceimpl jblm;


    @GetMapping("/see")
    public List<Job> getAlljob(){
        return jblm.Findall();
    }
    @PostMapping("/new")
    public String createjob(@RequestBody Job job){
        jblm.addjob(job);
        System.out.println("Service hit");
        return "add succesfully";
    }
    @GetMapping("/byid/{id}")
    public Job byid(@PathVariable Integer id){
        Job jb = jblm.getById(id);
        if(jb!=null)
             return jb;
        else
           return  null;
    }
    @DeleteMapping("/byid/{id}")
    public String deletebyid(@PathVariable Integer id){
        String ss = jblm.deletbyid(id);
        return ss;
    }
    @PutMapping("/update/{id}")
    public String update(@PathVariable Integer id,@RequestBody Job jb){
        String s = jblm.update(id,jb);
        return s;
    }
}
