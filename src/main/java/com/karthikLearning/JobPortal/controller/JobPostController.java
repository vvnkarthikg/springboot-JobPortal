package com.karthikLearning.JobPortal.controller;

import com.karthikLearning.JobPortal.model.JobPost;
import com.karthikLearning.JobPortal.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class JobPostController {

    @Autowired
    private JobService js;

    @GetMapping(path="jobPosts",produces = {"application/json"})
    public List<JobPost> getAllJobs(){
        return js.getAllJobs();
    }

    @GetMapping("jobPost/{postId}")
    public JobPost getJob(@PathVariable int postId){
        return js.getJob(postId);
    }

    //search by keyword
    @GetMapping("jobPosts/keyword/{keyword}")
    public List<JobPost> searchbyKeyword(@PathVariable String keyword){
        return js.searchbyKeyword(keyword);
    }

    @PostMapping(path="jobPost",consumes = {"application/json"})
    public void addJob(@RequestBody JobPost jb){
        js.addJob(jb);
    }

    @PutMapping("jobPost/{postId}")
    public void updateJob(@RequestBody JobPost jb){
         js.updateJob(jb);
    }

    @DeleteMapping("jobPost/{postId}")
    public void deleteJob(@PathVariable int postId){
        js.deleteJob(postId);
    }

    @GetMapping("load")
    public String loadData(){
        js.load();
        return "success";
    }

}
