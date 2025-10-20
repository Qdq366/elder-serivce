package com.ruoyi.manage.service;

import java.util.List;
import com.ruoyi.manage.domain.ServiceExecution;

/**
 * 服务人员填写的服务执行详情Service接口
 * 
 * @author 丁家政
 * @date 2025-10-17
 */
public interface IServiceExecutionService 
{
    /**
     * 查询服务人员填写的服务执行详情
     * 
     * @param id 服务人员填写的服务执行详情主键
     * @return 服务人员填写的服务执行详情
     */
    public ServiceExecution selectServiceExecutionById(Long id);

    /**
     * 查询服务人员填写的服务执行详情列表
     * 
     * @param serviceExecution 服务人员填写的服务执行详情
     * @return 服务人员填写的服务执行详情集合
     */
    public List<ServiceExecution> selectServiceExecutionList(ServiceExecution serviceExecution);

    /**
     * 新增服务人员填写的服务执行详情
     * 
     * @param serviceExecution 服务人员填写的服务执行详情
     * @return 结果
     */
    public int insertServiceExecution(ServiceExecution serviceExecution);

    /**
     * 修改服务人员填写的服务执行详情
     * 
     * @param serviceExecution 服务人员填写的服务执行详情
     * @return 结果
     */
    public int updateServiceExecution(ServiceExecution serviceExecution);

    /**
     * 批量删除服务人员填写的服务执行详情
     * 
     * @param ids 需要删除的服务人员填写的服务执行详情主键集合
     * @return 结果
     */
    public int deleteServiceExecutionByIds(Long[] ids);

    /**
     * 删除服务人员填写的服务执行详情信息
     * 
     * @param id 服务人员填写的服务执行详情主键
     * @return 结果
     */
    public int deleteServiceExecutionById(Long id);
}
