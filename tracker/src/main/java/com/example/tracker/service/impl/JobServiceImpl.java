package com.example.tracker.service.impl;

import com.example.tracker.entity.Job;
import com.example.tracker.mapper.JobMapper;
import com.example.tracker.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class JobServiceImpl implements JobService {
    
    @Autowired
    private JobMapper jobMapper;
    
    @Override
    public boolean addJob(Job job) {
        return jobMapper.insertJob(job) > 0;
    }
    
    @Override
    public boolean deleteJob(Integer id) {
        return jobMapper.deleteJob(id) > 0;
    }
    
    @Override
    public boolean updateJob(Job job) {
        return jobMapper.updateJob(job) > 0;
    }
    
    @Override
    public Job getJobById(Integer id) {
        return jobMapper.selectJobById(id);
    }
    
    @Override
    public List<Job> getAllJobs() {
        return jobMapper.selectAllJobs();
    }
    
    @Override
    public List<Job> getJobsByCondition(Map<String, Object> condition) {
        return jobMapper.selectJobsByCondition(condition);
    }
}