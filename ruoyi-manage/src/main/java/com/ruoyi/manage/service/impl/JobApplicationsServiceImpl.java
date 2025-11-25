package com.ruoyi.manage.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.manage.mapper.JobApplicationsMapper;
import com.ruoyi.manage.domain.JobApplications;
import com.ruoyi.manage.service.IJobApplicationsService;

/**
 * 应聘记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
@Service
public class JobApplicationsServiceImpl implements IJobApplicationsService 
{
    @Autowired
    private JobApplicationsMapper jobApplicationsMapper;

    /**
     * 查询应聘记录
     * 
     * @param id 应聘记录主键
     * @return 应聘记录
     */
    @Override
    public JobApplications selectJobApplicationsById(String id)
    {
        return jobApplicationsMapper.selectJobApplicationsById(id);
    }

    /**
     * 查询应聘记录列表
     * 
     * @param jobApplications 应聘记录
     * @return 应聘记录
     */
    @Override
    public List<JobApplications> selectJobApplicationsList(JobApplications jobApplications)
    {
        return jobApplicationsMapper.selectJobApplicationsList(jobApplications);
    }

    /**
     * 新增应聘记录
     * 
     * @param jobApplications 应聘记录
     * @return 结果
     */
    @Override
    public int insertJobApplications(JobApplications jobApplications)
    {
        return jobApplicationsMapper.insertJobApplications(jobApplications);
    }

    /**
     * 修改应聘记录
     * 
     * @param jobApplications 应聘记录
     * @return 结果
     */
    @Override
    public int updateJobApplications(JobApplications jobApplications)
    {
        return jobApplicationsMapper.updateJobApplications(jobApplications);
    }

    /**
     * 批量删除应聘记录
     * 
     * @param ids 需要删除的应聘记录主键
     * @return 结果
     */
    @Override
    public int deleteJobApplicationsByIds(String[] ids)
    {
        return jobApplicationsMapper.deleteJobApplicationsByIds(ids);
    }

    /**
     * 删除应聘记录信息
     * 
     * @param id 应聘记录主键
     * @return 结果
     */
    @Override
    public int deleteJobApplicationsById(String id)
    {
        return jobApplicationsMapper.deleteJobApplicationsById(id);
    }
}
