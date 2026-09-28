package com.ruoyi.manage.service.impl;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.framework.web.service.SysPermissionService;
import com.ruoyi.manage.domain.vo.ServiceReserveVo;
import lombok.extern.slf4j.Slf4j;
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
@Slf4j
@Service
public class ServiceReserveServiceImpl implements IServiceReserveService {

    @Autowired
    private SysPermissionService permissionService;

    @Autowired
    private ServiceReserveMapper serviceReserveMapper;

    /**
     * 查询服务预约申请与记录
     *
     * @param id 服务预约申请与记录主键
     * @return 服务预约申请与记录
     */
    @Override
    public ServiceReserve selectServiceReserveById(Long id) {
        return serviceReserveMapper.selectServiceReserveById(id);
    }

    /**
     * 查询服务预约申请与记录列表
     *
     * @param serviceReserve 服务预约申请与记录
     * @return 服务预约申请与记录
     */
    @Override
    public List<ServiceReserve> selectServiceReserveList(ServiceReserve serviceReserve) {

        return serviceReserveMapper.selectServiceReserveList(serviceReserve);
    }

    /**
     * 新增服务预约申请与记录
     *
     * @param serviceReserve 服务预约申请与记录
     * @return 结果
     */
    @Override
    public int insertServiceReserve(ServiceReserve serviceReserve) {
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
    public int updateServiceReserve(ServiceReserve serviceReserve) {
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
    public int deleteServiceReserveByIds(Long[] ids) {
        return serviceReserveMapper.deleteServiceReserveByIds(ids);
    }

    /**
     * 删除服务预约申请与记录信息
     *
     * @param id 服务预约申请与记录主键
     * @return 结果
     */
    @Override
    public int deleteServiceReserveById(Long id) {
        return serviceReserveMapper.deleteServiceReserveById(id);
    }


    @Override
    public List<ServiceReserveVo> selectServiceReserveVoList(ServiceReserveVo serviceReserve) {

        // 从数据库查询所有预约记录
        List<ServiceReserveVo> volist = serviceReserveMapper.selectServiceReserveVoList(serviceReserve);
        log.info("查询结果：{}", volist);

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

        // --------- 以下是正常登录用户的逻辑 ---------

        SysUser user = loginUser.getUser();
        Long userId = user.getUserId();

        log.info("登录用户对象：{}", user);
        log.info("登录用户ID：{}", userId);

        Set<String> roles = permissionService.getRolePermission(user);

        if (user.isAdmin() || roles.contains("DISP") || roles.contains("STAFF")) {
            return volist; // 管理员 / 调度员 / 工作人员 → 全部可看
        }

        // 普通用户 → 只能查看自己相关的数据
        List<ServiceReserveVo> filteredList = volist.stream()
                .filter(vo -> vo.getElderUser() != null
                        && vo.getElderUser().getUserId() != null
                        && vo.getElderUser().getUserId().equals(userId))
                .collect(Collectors.toList());

        log.info("过滤后仅保留当前用户({})的记录，共 {} 条", userId, filteredList.size());

        return filteredList;
    }

}
