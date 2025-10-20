package com.ruoyi.manage.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.manage.mapper.ServiceExecutionMapper;
import com.ruoyi.manage.domain.ServiceExecution;
import com.ruoyi.manage.service.IServiceExecutionService;

/**
 * 服务人员填写的服务执行详情Service业务层处理
 * 
 * @author 丁家政
 * @date 2025-10-17
 */
@Service
public class ServiceExecutionServiceImpl implements IServiceExecutionService 
{
    @Autowired
    private ServiceExecutionMapper serviceExecutionMapper;

    /**
     * 查询服务人员填写的服务执行详情
     * 
     * @param id 服务人员填写的服务执行详情主键
     * @return 服务人员填写的服务执行详情
     */
    @Override
    public ServiceExecution selectServiceExecutionById(Long id)
    {
        return serviceExecutionMapper.selectServiceExecutionById(id);
    }

    /**
     * 查询服务人员填写的服务执行详情列表
     * 
     * @param serviceExecution 服务人员填写的服务执行详情
     * @return 服务人员填写的服务执行详情
     */
    @Override
    public List<ServiceExecution> selectServiceExecutionList(ServiceExecution serviceExecution)
    {
        return serviceExecutionMapper.selectServiceExecutionList(serviceExecution);
    }

    /**
     * 新增服务人员填写的服务执行详情
     * 
     * @param serviceExecution 服务人员填写的服务执行详情
     * @return 结果
     */
    @Override
    public int insertServiceExecution(ServiceExecution serviceExecution)
    {
        serviceExecution.setCreateTime(DateUtils.getNowDate());
        serviceExecution.setServiceTime(DateUtils.getNowDate());
        return serviceExecutionMapper.insertServiceExecution(serviceExecution);
    }

    /**
     * 修改服务人员填写的服务执行详情
     * 
     * @param serviceExecution 服务人员填写的服务执行详情
     * @return 结果
     */
    @Override
    public int updateServiceExecution(ServiceExecution serviceExecution)
    {
        serviceExecution.setUpdateTime(DateUtils.getNowDate());
        return serviceExecutionMapper.updateServiceExecution(serviceExecution);
    }

    /**
     * 批量删除服务人员填写的服务执行详情
     * 
     * @param ids 需要删除的服务人员填写的服务执行详情主键
     * @return 结果
     */
    @Override
    public int deleteServiceExecutionByIds(Long[] ids)
    {
        return serviceExecutionMapper.deleteServiceExecutionByIds(ids);
    }

    /**
     * 删除服务人员填写的服务执行详情信息
     * 
     * @param id 服务人员填写的服务执行详情主键
     * @return 结果
     */
    @Override
    public int deleteServiceExecutionById(Long id)
    {
        return serviceExecutionMapper.deleteServiceExecutionById(id);
    }
}
