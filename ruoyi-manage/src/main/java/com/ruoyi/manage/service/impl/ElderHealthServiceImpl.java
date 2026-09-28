package com.ruoyi.manage.service.impl;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.framework.web.service.SysPermissionService;
import com.ruoyi.manage.domain.vo.ElderHealthVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.manage.mapper.ElderHealthMapper;
import com.ruoyi.manage.domain.ElderHealth;
import com.ruoyi.manage.service.IElderHealthService;

/**
 * 老人健康状况登记Service业务层处理
 * 
 * @author 丁家政
 * @date 2025-10-18
 */
@Slf4j
@Service
public class ElderHealthServiceImpl implements IElderHealthService 
{
    @Autowired
    private SysPermissionService permissionService;
    @Autowired
    private ElderHealthMapper elderHealthMapper;

    /**
     * 查询老人健康状况登记
     * 
     * @param id 老人健康状况登记主键
     * @return 老人健康状况登记
     */
    @Override
    public ElderHealth selectElderHealthById(Long id)
    {
        return elderHealthMapper.selectElderHealthById(id);
    }

    /**
     * 查询老人健康状况登记列表
     * 
     * @param elderHealth 老人健康状况登记
     * @return 老人健康状况登记
     */
    @Override
    public List<ElderHealth> selectElderHealthList(ElderHealth elderHealth)
    {
        return elderHealthMapper.selectElderHealthList(elderHealth);
    }

    /**
     * 新增老人健康状况登记
     * 
     * @param elderHealth 老人健康状况登记
     * @return 结果
     */
    @Override
    public int insertElderHealth(ElderHealth elderHealth)
    {
        elderHealth.setCreateTime(DateUtils.getNowDate());
        return elderHealthMapper.insertElderHealth(elderHealth);
    }

    /**
     * 修改老人健康状况登记
     * 
     * @param elderHealth 老人健康状况登记
     * @return 结果
     */
    @Override
    public int updateElderHealth(ElderHealth elderHealth)
    {
        elderHealth.setUpdateTime(DateUtils.getNowDate());
        return elderHealthMapper.updateElderHealth(elderHealth);
    }

    /**
     * 批量删除老人健康状况登记
     * 
     * @param ids 需要删除的老人健康状况登记主键
     * @return 结果
     */
    @Override
    public int deleteElderHealthByIds(Long[] ids)
    {
        return elderHealthMapper.deleteElderHealthByIds(ids);
    }

    /**
     * 删除老人健康状况登记信息
     * 
     * @param id 老人健康状况登记主键
     * @return 结果
     */
    @Override
    public int deleteElderHealthById(Long id)
    {
        return elderHealthMapper.deleteElderHealthById(id);
    }


    public List<ElderHealthVo> selectElderHealthVo(ElderHealthVo elderHealthVo){
        List<ElderHealthVo> volist = elderHealthMapper.selectElderHealthVo(elderHealthVo);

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

        if(user.isAdmin()||roles.contains("DISP")){
            return volist;
        }
        List<ElderHealthVo> filteredList = volist.stream().filter(vo->vo.getElderUser()!=null
        && vo.getElderUser().getUserId()!=null
        && vo.getElderUser().getUserId().equals(UserId)).collect(Collectors.toList());

        return filteredList;
    }
}
