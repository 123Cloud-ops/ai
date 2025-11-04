-- 创建数据库（如果不存在）
CREATE DATABASE IF NOT EXISTS job_tracker DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 使用数据库
USE job_tracker;

-- 创建job表
CREATE TABLE IF NOT EXISTS job (
    id INT AUTO_INCREMENT PRIMARY KEY,
    company_name VARCHAR(255) NOT NULL COMMENT '企业名称',
    job_name VARCHAR(255) NOT NULL COMMENT '岗位名称',
    salary VARCHAR(100) COMMENT '薪资',
    requirements TEXT COMMENT '具体要求',
    location VARCHAR(255) COMMENT '工作地点',
    create_time DATETIME NOT NULL COMMENT '创建时间',
    update_time DATETIME NOT NULL COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='IT岗位记录表';

-- 插入一些测试数据
INSERT INTO job (company_name, job_name, salary, requirements, location, create_time, update_time)
VALUES 
('腾讯科技', 'Java开发工程师', '25K-40K', '熟悉Spring Boot、MySQL等技术栈', '深圳', NOW(), NOW()),
('阿里巴巴', '前端开发工程师', '20K-35K', '精通Vue/React，有大型项目经验', '杭州', NOW(), NOW()),
('百度', 'Python开发工程师', '22K-38K', '熟悉Django/Flask框架', '北京', NOW(), NOW());