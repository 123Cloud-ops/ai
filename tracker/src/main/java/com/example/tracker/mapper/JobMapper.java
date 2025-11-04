package com.example.tracker.mapper;

import com.example.tracker.entity.Job;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface JobMapper {
    // 添加岗位
    int insertJob(Job job);
    
    // 删除岗位
    int deleteJob(Integer id);
    
    // 更新岗位
    int updateJob(Job job);
    
    // 根据ID查询岗位
    Job selectJobById(Integer id);
    
    // 查询所有岗位
    List<Job> selectAllJobs();
    
    // 条件查询岗位
    List<Job> selectJobsByCondition(Map<String, Object> condition);
}