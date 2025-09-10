package com.ruoyi.manage.mapper;

import java.util.List;
import com.ruoyi.manage.domain.ServiceItem;

/**
 * 可预约的服务项目维护Mapper接口
 * 
 * @author 丁家政
 * @date 2025-09-05
 */
public interface ServiceItemMapper 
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
     * 删除可预约的服务项目维护
     * 
     * @param id 可预约的服务项目维护主键
     * @return 结果
     */
    public int deleteServiceItemById(Long id);

    /**
     * 批量删除可预约的服务项目维护
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteServiceItemByIds(Long[] ids);
}
