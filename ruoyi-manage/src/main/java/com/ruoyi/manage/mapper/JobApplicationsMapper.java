package com.ruoyi.manage.mapper;

import java.util.List;
import com.ruoyi.manage.domain.JobApplications;

/**
 * 应聘记录Mapper接口
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
public interface JobApplicationsMapper 
{
    /**
     * 查询应聘记录
     * 
     * @param id 应聘记录主键
     * @return 应聘记录
     */
    public JobApplications selectJobApplicationsById(String id);

    /**
     * 查询应聘记录列表
     * 
     * @param jobApplications 应聘记录
     * @return 应聘记录集合
     */
    public List<JobApplications> selectJobApplicationsList(JobApplications jobApplications);

    /**
     * 新增应聘记录
     * 
     * @param jobApplications 应聘记录
     * @return 结果
     */
    public int insertJobApplications(JobApplications jobApplications);

    /**
     * 修改应聘记录
     * 
     * @param jobApplications 应聘记录
     * @return 结果
     */
    public int updateJobApplications(JobApplications jobApplications);

    /**
     * 删除应聘记录
     * 
     * @param id 应聘记录主键
     * @return 结果
     */
    public int deleteJobApplicationsById(String id);

    /**
     * 批量删除应聘记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteJobApplicationsByIds(String[] ids);
}
