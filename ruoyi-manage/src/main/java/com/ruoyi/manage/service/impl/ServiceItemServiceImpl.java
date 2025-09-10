package com.ruoyi.manage.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.manage.mapper.ServiceItemMapper;
import com.ruoyi.manage.domain.ServiceItem;
import com.ruoyi.manage.service.IServiceItemService;

/**
 * 可预约的服务项目维护Service业务层处理
 * 
 * @author 丁家政
 * @date 2025-09-05
 */
@Service
public class ServiceItemServiceImpl implements IServiceItemService 
{
    @Autowired
    private ServiceItemMapper serviceItemMapper;

    /**
     * 查询可预约的服务项目维护
     * 
     * @param id 可预约的服务项目维护主键
     * @return 可预约的服务项目维护
     */
    @Override
    public ServiceItem selectServiceItemById(Long id)
    {
        return serviceItemMapper.selectServiceItemById(id);
    }

    /**
     * 查询可预约的服务项目维护列表
     * 
     * @param serviceItem 可预约的服务项目维护
     * @return 可预约的服务项目维护
     */
    @Override
    public List<ServiceItem> selectServiceItemList(ServiceItem serviceItem)
    {
        return serviceItemMapper.selectServiceItemList(serviceItem);
    }

    /**
     * 新增可预约的服务项目维护
     * 
     * @param serviceItem 可预约的服务项目维护
     * @return 结果
     */
    @Override
    public int insertServiceItem(ServiceItem serviceItem)
    {
        serviceItem.setCreateTime(DateUtils.getNowDate());
        return serviceItemMapper.insertServiceItem(serviceItem);
    }

    /**
     * 修改可预约的服务项目维护
     * 
     * @param serviceItem 可预约的服务项目维护
     * @return 结果
     */
    @Override
    public int updateServiceItem(ServiceItem serviceItem)
    {
        serviceItem.setUpdateTime(DateUtils.getNowDate());
        return serviceItemMapper.updateServiceItem(serviceItem);
    }

    /**
     * 批量删除可预约的服务项目维护
     * 
     * @param ids 需要删除的可预约的服务项目维护主键
     * @return 结果
     */
    @Override
    public int deleteServiceItemByIds(Long[] ids)
    {
        return serviceItemMapper.deleteServiceItemByIds(ids);
    }

    /**
     * 删除可预约的服务项目维护信息
     * 
     * @param id 可预约的服务项目维护主键
     * @return 结果
     */
    @Override
    public int deleteServiceItemById(Long id)
    {
        return serviceItemMapper.deleteServiceItemById(id);
    }
}
