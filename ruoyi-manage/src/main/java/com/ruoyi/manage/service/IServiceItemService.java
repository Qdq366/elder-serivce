package com.ruoyi.manage.service;

import java.util.List;
import com.ruoyi.manage.domain.ServiceItem;

/**
 * 可预约的服务项目维护Service接口
 * 
 * @author 丁家政
 * @date 2025-09-05
 */
public interface IServiceItemService 
{
    /**
     * 查询可预约的服务项目维护
     * 
     * @param id 可预约的服务项目维护主键
     * @return 可预约的服务项目维护
     */
    public ServiceItem selectServiceItemById(Long id);

    /**
     * 查询可预约的服务项目维护列表
     * 
     * @param serviceItem 可预约的服务项目维护
     * @return 可预约的服务项目维护集合
     */
    public List<ServiceItem> selectServiceItemList(ServiceItem serviceItem);

    /**
     * 新增可预约的服务项目维护
     * 
     * @param serviceItem 可预约的服务项目维护
     * @return 结果
     */
    public int insertServiceItem(ServiceItem serviceItem);

    /**
     * 修改可预约的服务项目维护
     * 
     * @param serviceItem 可预约的服务项目维护
     * @return 结果
     */
    public int updateServiceItem(ServiceItem serviceItem);

    /**
     * 批量删除可预约的服务项目维护
     * 
     * @param ids 需要删除的可预约的服务项目维护主键集合
     * @return 结果
     */
    public int deleteServiceItemByIds(Long[] ids);

    /**
     * 删除可预约的服务项目维护信息
     * 
     * @param id 可预约的服务项目维护主键
     * @return 结果
     */
    public int deleteServiceItemById(Long id);
}
