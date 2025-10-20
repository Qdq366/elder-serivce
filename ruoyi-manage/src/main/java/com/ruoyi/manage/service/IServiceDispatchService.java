package com.ruoyi.manage.service;

import java.util.List;
import com.ruoyi.manage.domain.ServiceDispatch;
import com.ruoyi.manage.domain.ServiceUser;
import com.ruoyi.manage.domain.vo.ServiceDispatchVo;

/**
 * 服务人员的派单与分发Service接口
 * 
 * @author 丁家政
 * @date 2025-10-15
 */
public interface IServiceDispatchService 
{
    /**
     * 查询服务人员的派单与分发
     * 
     * @param id 服务人员的派单与分发主键
     * @return 服务人员的派单与分发
     */
    public ServiceDispatch selectServiceDispatchById(Long id);

    /**
     * 查询服务人员的派单与分发列表
     * 
     * @param serviceDispatch 服务人员的派单与分发
     * @return 服务人员的派单与分发集合
     */
    public List<ServiceDispatch> selectServiceDispatchList(ServiceDispatch serviceDispatch);

    /**
     * 新增服务人员的派单与分发
     * 
     * @param serviceDispatch 服务人员的派单与分发
     * @return 结果
     */
    public int insertServiceDispatch(ServiceDispatch serviceDispatch);

    /**
     * 修改服务人员的派单与分发
     * 
     * @param serviceDispatch 服务人员的派单与分发
     * @return 结果
     */
    public int updateServiceDispatch(ServiceDispatch serviceDispatch);

    /**
     * 批量删除服务人员的派单与分发
     * 
     * @param ids 需要删除的服务人员的派单与分发主键集合
     * @return 结果
     */
    public int deleteServiceDispatchByIds(Long[] ids);

    /**
     * 删除服务人员的派单与分发信息
     * 
     * @param id 服务人员的派单与分发主键
     * @return 结果
     */
    public int deleteServiceDispatchById(Long id);


    public List<ServiceUser> selectUsersWithRole101();

    public List<ServiceDispatchVo> selectServiceDispatchVoList(ServiceDispatchVo serviceDispatchVo);

}
