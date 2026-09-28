package com.ruoyi.manage.service.impl;

import java.util.List;
import java.util.Set;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.framework.web.service.SysPermissionService;
import com.ruoyi.manage.domain.vo.ElderInfoVo;
import com.ruoyi.manage.domain.vo.ElderUserVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.manage.mapper.ElderInfoMapper;
import com.ruoyi.manage.domain.ElderInfo;
import com.ruoyi.manage.service.IElderInfoService;

/**
 * 老人基本信息档案Service业务层处理
 * 
 * @author 丁家政
 * @date 2025-08-27
 */
@Slf4j
@Service
public class ElderInfoServiceImpl implements IElderInfoService
{
    @Autowired
    private SysPermissionService permissionService;
    @Autowired
    private ElderInfoMapper elderInfoMapper;

    /**
     * 查询老人基本信息档案
     * 
     * @param id 老人基本信息档案主键
     * @return 老人基本信息档案
     */
    @Override
    public ElderInfo selectElderInfoById(Long id)
    {
        return elderInfoMapper.selectElderInfoById(id);
    }

    /**
     * 查询老人基本信息档案列表
     * 
     * @param elderInfo 老人基本信息档案
     * @return 老人基本信息档案
     */
    @Override
    public List<ElderInfo> selectElderInfoList(ElderInfo elderInfo)
    {
        return elderInfoMapper.selectElderInfoList(elderInfo);
    }

    /**
     * 新增老人基本信息档案
     * 
     * @param elderInfo 老人基本信息档案
     * @return 结果
     */
    @Override
    public int insertElderInfo(ElderInfo elderInfo)
    {
        elderInfo.setCreateTime(DateUtils.getNowDate());
        return elderInfoMapper.insertElderInfo(elderInfo);
    }

    /**
     * 修改老人基本信息档案
     * 
     * @param elderInfo 老人基本信息档案
     * @return 结果
     */
    @Override
    public int updateElderInfo(ElderInfo elderInfo)
    {
        elderInfo.setUpdateTime(DateUtils.getNowDate());
        return elderInfoMapper.updateElderInfo(elderInfo);
    }

    /**
     * 批量删除老人基本信息档案
     * 
     * @param ids 需要删除的老人基本信息档案主键
     * @return 结果
     */
    @Override
    public int deleteElderInfoByIds(Long[] ids)
    {
        return elderInfoMapper.deleteElderInfoByIds(ids);
    }

    /**
     * 删除老人基本信息档案信息
     * 
     * @param id 老人基本信息档案主键
     * @return 结果
     */
    @Override
    public int deleteElderInfoById(Long id)
    {
        return elderInfoMapper.deleteElderInfoById(id);
    }

    @Override
    public List<ElderInfoVo> selectElderInfoWithUserAndRole(String nickName, String address ,Integer elderId) {
        // 获取当前登录用户
        Set<String> roles = permissionService.getRolePermission(SecurityUtils.getLoginUser().getUser());
        SysUser user = SecurityUtils.getLoginUser().getUser();
        Long userId = user.getUserId();

        // ⭐ 判断是否为匿名访问（未登录）
        LoginUser loginUser = null;
        try {
            loginUser = SecurityUtils.getLoginUser();
        } catch (Exception e) {
            log.info("检测到匿名访问，跳过用户过滤");
        }

        if (loginUser == null) {
            return elderInfoMapper.selectElderInfoWithUserAndRole(nickName, address, elderId,userId);
        }

        log.info("当前登录用户ID：{}", userId);

        if (user.isAdmin() || roles.contains("DISP")){
            return elderInfoMapper.selectElderInfoWithUserAndRole(nickName, address, elderId,null);
        }

        return elderInfoMapper.selectElderInfoWithUserAndRole(nickName, address, elderId,userId);
    }

    public List<ElderUserVo> selectUsersWithRole102(){
        return elderInfoMapper.selectUsersWithRole102();
    }

    public List<ElderUserVo> selectUsersWithRole103(){
        return elderInfoMapper.selectUsersWithRole103();
    }
}
