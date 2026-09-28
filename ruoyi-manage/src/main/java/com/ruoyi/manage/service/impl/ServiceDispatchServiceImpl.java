package com.ruoyi.manage.service.impl;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.framework.web.service.SysPermissionService;
import com.ruoyi.manage.domain.ServiceUser;
import com.ruoyi.manage.domain.vo.ServiceDispatchVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.manage.mapper.ServiceDispatchMapper;
import com.ruoyi.manage.domain.ServiceDispatch;
import com.ruoyi.manage.service.IServiceDispatchService;

/**
 * 服务人员的派单与分发Service业务层处理
 * 
 * @author 丁家政
 * @date 2025-10-15
 */
@Slf4j
@Service
public class ServiceDispatchServiceImpl implements IServiceDispatchService 
{

    @Autowired
    private SysPermissionService permissionService;
    @Autowired
    private ServiceDispatchMapper serviceDispatchMapper;

    /**
     * 查询服务人员的派单与分发
     * 
     * @param id 服务人员的派单与分发主键
     * @return 服务人员的派单与分发
     */
    @Override
    public ServiceDispatch selectServiceDispatchById(Long id)
    {
        return serviceDispatchMapper.selectServiceDispatchById(id);
    }

    /**
     * 查询服务人员的派单与分发列表
     * 
     * @param serviceDispatch 服务人员的派单与分发
     * @return 服务人员的派单与分发
     */
    @Override
    public List<ServiceDispatch> selectServiceDispatchList(ServiceDispatch serviceDispatch)
    {
        return serviceDispatchMapper.selectServiceDispatchList(serviceDispatch);
    }

    /**
     * 新增服务人员的派单与分发
     * 
     * @param serviceDispatch 服务人员的派单与分发
     * @return 结果
     */
    @Override
    public int insertServiceDispatch(ServiceDispatch serviceDispatch)
    {
        serviceDispatch.setCreateTime(DateUtils.getNowDate());
        serviceDispatch.setDispatchTime(DateUtils.getNowDate());
        return serviceDispatchMapper.insertServiceDispatch(serviceDispatch);
    }

    /**
     * 修改服务人员的派单与分发
     * 
     * @param serviceDispatch 服务人员的派单与分发
     * @return 结果
     */
    @Override
    public int updateServiceDispatch(ServiceDispatch serviceDispatch)
    {
        serviceDispatch.setUpdateTime(DateUtils.getNowDate());
        return serviceDispatchMapper.updateServiceDispatch(serviceDispatch);
    }

    /**
     * 批量删除服务人员的派单与分发
     * 
     * @param ids 需要删除的服务人员的派单与分发主键
     * @return 结果
     */
    @Override
    public int deleteServiceDispatchByIds(Long[] ids)
    {
        return serviceDispatchMapper.deleteServiceDispatchByIds(ids);
    }

    /**
     * 删除服务人员的派单与分发信息
     * 
     * @param id 服务人员的派单与分发主键
     * @return 结果
     */
    @Override
    public int deleteServiceDispatchById(Long id)
    {
        return serviceDispatchMapper.deleteServiceDispatchById(id);
    }


    public List<ServiceUser> selectUsersWithRole101(){
        return serviceDispatchMapper.selectUsersWithRole101();
    }

    public List<ServiceDispatchVo> selectServiceDispatchVoList(ServiceDispatchVo serviceDispatchVo){
        List<ServiceDispatchVo> volist = serviceDispatchMapper.selectServiceDispatchVoList(serviceDispatchVo);

        // ⭐ 判断是否为匿名访问（未登录）
        LoginUser loginUser = null;
        try {
            loginUser = SecurityUtils.getLoginUser();
        } catch (Exception e) {
            log.info("检测到匿名访问，跳过用户过滤");
        }

        // 如果 loginUser == null，则说明是匿名访问 → 直接返回 volist
        if (loginUser == null) {
            return volist;
        }

        SysUser user = SecurityUtils.getLoginUser().getUser();
        Long UserId = user.getUserId();

        Set<String> roles = permissionService.getRolePermission(SecurityUtils.getLoginUser().getUser());
        log.info("用户权限：{}",roles);
        if(user.isAdmin()||roles.contains("DISP")||roles.contains("STAFF")){
            return volist;
        }


        List<ServiceDispatchVo> filteredList = volist.stream().filter(
                vo->vo.getServiceReserveVo().getElderUser()!=null
                && vo.getServiceReserveVo().getElderUser().getUserId()!=null
                && vo.getServiceReserveVo().getElderUser().getUserId().equals(UserId)
        ).collect(Collectors.toList());

        return filteredList;
//        return volist;
    }

}
