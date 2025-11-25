package com.ruoyi.manage.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.manage.mapper.ServicePersonnelMapper;
import com.ruoyi.manage.domain.ServicePersonnel;
import com.ruoyi.manage.service.IServicePersonnelService;

/**
 * 服务人员登记Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
@Service
public class ServicePersonnelServiceImpl implements IServicePersonnelService 
{
    @Autowired
    private ServicePersonnelMapper servicePersonnelMapper;

    /**
     * 查询服务人员登记
     * 
     * @param id 服务人员登记主键
     * @return 服务人员登记
     */
    @Override
    public ServicePersonnel selectServicePersonnelById(String id)
    {
        return servicePersonnelMapper.selectServicePersonnelById(id);
    }

    /**
     * 查询服务人员登记列表
     * 
     * @param servicePersonnel 服务人员登记
     * @return 服务人员登记
     */
    @Override
    public List<ServicePersonnel> selectServicePersonnelList(ServicePersonnel servicePersonnel)
    {
        return servicePersonnelMapper.selectServicePersonnelList(servicePersonnel);
    }

    /**
     * 新增服务人员登记
     * 
     * @param servicePersonnel 服务人员登记
     * @return 结果
     */
    @Override
    public int insertServicePersonnel(ServicePersonnel servicePersonnel)
    {
        return servicePersonnelMapper.insertServicePersonnel(servicePersonnel);
    }

    /**
     * 修改服务人员登记
     * 
     * @param servicePersonnel 服务人员登记
     * @return 结果
     */
    @Override
    public int updateServicePersonnel(ServicePersonnel servicePersonnel)
    {
        return servicePersonnelMapper.updateServicePersonnel(servicePersonnel);
    }

    /**
     * 批量删除服务人员登记
     * 
     * @param ids 需要删除的服务人员登记主键
     * @return 结果
     */
    @Override
    public int deleteServicePersonnelByIds(String[] ids)
    {
        return servicePersonnelMapper.deleteServicePersonnelByIds(ids);
    }

    /**
     * 删除服务人员登记信息
     * 
     * @param id 服务人员登记主键
     * @return 结果
     */
    @Override
    public int deleteServicePersonnelById(String id)
    {
        return servicePersonnelMapper.deleteServicePersonnelById(id);
    }
}
