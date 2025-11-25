package com.ruoyi.manage.mapper;

import java.util.List;
import com.ruoyi.manage.domain.ServicePersonnel;

/**
 * 服务人员登记Mapper接口
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
public interface ServicePersonnelMapper 
{
    /**
     * 查询服务人员登记
     * 
     * @param id 服务人员登记主键
     * @return 服务人员登记
     */
    public ServicePersonnel selectServicePersonnelById(String id);

    /**
     * 查询服务人员登记列表
     * 
     * @param servicePersonnel 服务人员登记
     * @return 服务人员登记集合
     */
    public List<ServicePersonnel> selectServicePersonnelList(ServicePersonnel servicePersonnel);

    /**
     * 新增服务人员登记
     * 
     * @param servicePersonnel 服务人员登记
     * @return 结果
     */
    public int insertServicePersonnel(ServicePersonnel servicePersonnel);

    /**
     * 修改服务人员登记
     * 
     * @param servicePersonnel 服务人员登记
     * @return 结果
     */
    public int updateServicePersonnel(ServicePersonnel servicePersonnel);

    /**
     * 删除服务人员登记
     * 
     * @param id 服务人员登记主键
     * @return 结果
     */
    public int deleteServicePersonnelById(String id);

    /**
     * 批量删除服务人员登记
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteServicePersonnelByIds(String[] ids);
}
