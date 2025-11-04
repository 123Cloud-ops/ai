package com.example.tracker.controller;

import com.example.tracker.entity.Job;
import com.example.tracker.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/jobs")
public class JobController {
    
    @Autowired
    private JobService jobService;
    
    // 添加岗位
    @PostMapping
    public Map<String, Object> addJob(@RequestBody Job job) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = jobService.addJob(job);
            if (success) {
                result.put("code", 200);
                result.put("message", "添加成功");
                result.put("data", job);
            } else {
                result.put("code", 400);
                result.put("message", "添加失败");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "添加失败：" + e.getMessage());
        }
        return result;
    }
    
    // 删除岗位
    @DeleteMapping("/{id}")
    public Map<String, Object> deleteJob(@PathVariable Integer id) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = jobService.deleteJob(id);
            if (success) {
                result.put("code", 200);
                result.put("message", "删除成功");
            } else {
                result.put("code", 400);
                result.put("message", "删除失败");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "删除失败：" + e.getMessage());
        }
        return result;
    }
    
    // 更新岗位
    @PutMapping("/{id}")
    public Map<String, Object> updateJob(@PathVariable Integer id, @RequestBody Job job) {
        Map<String, Object> result = new HashMap<>();
        try {
            job.setId(id);
            boolean success = jobService.updateJob(job);
            if (success) {
                result.put("code", 200);
                result.put("message", "更新成功");
                result.put("data", job);
            } else {
                result.put("code", 400);
                result.put("message", "更新失败");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "更新失败：" + e.getMessage());
        }
        return result;
    }
    
    // 根据ID查询岗位
    @GetMapping("/{id}")
    public Map<String, Object> getJobById(@PathVariable Integer id) {
        Map<String, Object> result = new HashMap<>();
        try {
            Job job = jobService.getJobById(id);
            if (job != null) {
                result.put("code", 200);
                result.put("data", job);
            } else {
                result.put("code", 404);
                result.put("message", "岗位不存在");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "查询失败：" + e.getMessage());
        }
        return result;
    }
    
    // 查询所有岗位
    @GetMapping
    public Map<String, Object> getAllJobs() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Job> jobs = jobService.getAllJobs();
            result.put("code", 200);
            result.put("data", jobs);
            result.put("total", jobs.size());
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "查询失败：" + e.getMessage());
        }
        return result;
    }
    
    // 条件查询岗位
    @GetMapping("/search")
    public Map<String, Object> searchJobs(
            @RequestParam(required = false) String companyName,
            @RequestParam(required = false) String jobName,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) String salary,
            @RequestParam(required = false) String filterCompany,
            @RequestParam(required = false) String filterLocation,
            @RequestParam(required = false) String filterSalary) {
        Map<String, Object> result = new HashMap<>();
        try {
            Map<String, Object> condition = new HashMap<>();
            condition.put("companyName", companyName);
            condition.put("jobName", jobName);
            condition.put("location", location);
            condition.put("salary", salary);
            // 添加筛选条件
            condition.put("filterCompany", filterCompany);
            condition.put("filterLocation", filterLocation);
            condition.put("filterSalary", filterSalary);
            
            List<Job> jobs = jobService.getJobsByCondition(condition);
            result.put("code", 200);
            result.put("data", jobs);
            result.put("total", jobs.size());
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "查询失败：" + e.getMessage());
        }
        return result;
    }
}