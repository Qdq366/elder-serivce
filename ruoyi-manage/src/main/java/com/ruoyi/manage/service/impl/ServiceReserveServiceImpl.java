package com.ruoyi.manage.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.manage.domain.vo.ServiceReserveVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.manage.mapper.ServiceReserveMapper;
import com.ruoyi.manage.domain.ServiceReserve;
import com.ruoyi.manage.service.IServiceReserveService;

/**
 * 服务预约申请与记录Service业务层处理
 * 
 * @author 丁家政
 * @date 2025-09-05
 */
@Service
public class ServiceReserveServiceImpl implements IServiceReserveService 
{

    @Autowired
    private ServiceReserveMapper serviceReserveMapper;

    /**
     * 查询服务预约申请与记录
     * 
     * @param id 服务预约申请与记录主键
     * @return 服务预约申请与记录
     */
    @Override
    public ServiceReserve selectServiceReserveById(Long id)
    {
        return serviceReserveMapper.selectServiceReserveById(id);
    }

    /**
     * 查询服务预约申请与记录列表
     * 
     * @param serviceReserve 服务预约申请与记录
     * @return 服务预约申请与记录
     */
    @Override
    public List<ServiceReserve> selectServiceReserveList(ServiceReserve serviceReserve)
    {
        return serviceReserveMapper.selectServiceReserveList(serviceReserve);
    }

    /**
     * 新增服务预约申请与记录
     * 
     * @param serviceReserve 服务预约申请与记录
     * @return 结果
     */
    @Override
    public int insertServiceReserve(ServiceReserve serviceReserve)
    {
        serviceReserve.setCreateTime(DateUtils.getNowDate());
        serviceReserve.setAuditTime(DateUtils.getNowDate());
        return serviceReserveMapper.insertServiceReserve(serviceReserve);
    }

    /**
     * 修改服务预约申请与记录
     * 
     * @param serviceReserve 服务预约申请与记录
     * @return 结果
     */
    @Override
    public int updateServiceReserve(ServiceReserve serviceReserve)
    {
        serviceReserve.setUpdateTime(DateUtils.getNowDate());
        serviceReserve.setAuditTime(DateUtils.getNowDate());
        return serviceReserveMapper.updateServiceReserve(serviceReserve);
    }

    /**
     * 批量删除服务预约申请与记录
     * 
     * @param ids 需要删除的服务预约申请与记录主键
     * @return 结果
     */
    @Override
    public int deleteServiceReserveByIds(Long[] ids)
    {
        return serviceReserveMapper.deleteServiceReserveByIds(ids);
    }

    /**
     * 删除服务预约申请与记录信息
     * 
     * @param id 服务预约申请与记录主键
     * @return 结果
     */
    @Override
    public int deleteServiceReserveById(Long id)
    {
        return serviceReserveMapper.deleteServiceReserveById(id);
    }


    public List<ServiceReserveVo> selectServiceReserveVoList(ServiceReserveVo serviceReserve)
    {
        return serviceReserveMapper.selectServiceReserveVoList(serviceReserve);
    }


}
