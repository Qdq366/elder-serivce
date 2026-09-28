package com.ruoyi.manage.service.impl;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.framework.web.service.SysPermissionService;
import com.ruoyi.manage.domain.vo.ElderContactVo;
import com.ruoyi.system.domain.SysUserRole;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.manage.mapper.ElderContactMapper;
import com.ruoyi.manage.domain.ElderContact;
import com.ruoyi.manage.service.IElderContactService;

/**
 * 老人家属联系人信息Service业务层处理
 * 
 * @author 丁家政
 * @date 2025-09-01
 */
@Slf4j
@Service
public class ElderContactServiceImpl implements IElderContactService 
{
    @Autowired
    private SysPermissionService permissionService;

    @Autowired
    private ElderContactMapper elderContactMapper;

    /**
     * 查询老人家属联系人信息
     * 
     * @param id 老人家属联系人信息主键
     * @return 老人家属联系人信息
     */
    @Override
    public ElderContact selectElderContactById(Long id)
    {
        return elderContactMapper.selectElderContactById(id);
    }

    /**
     * 查询老人家属联系人信息列表
     * 
     * @param elderContact 老人家属联系人信息
     * @return 老人家属联系人信息
     */
    @Override
    public List<ElderContact> selectElderContactList(ElderContact elderContact)
    {
        return elderContactMapper.selectElderContactList(elderContact);
    }


    public List<ElderContactVo> selectElderContactListVo(ElderContactVo elderContact){
        List<ElderContactVo> voList = elderContactMapper.selectElderContactListVo(elderContact);
        log.info("查询结果：{}",voList);

        // ⭐ 判断是否为匿名访问（未登录）
        LoginUser loginUser = null;
        try {
            loginUser = SecurityUtils.getLoginUser();
        } catch (Exception e) {
            log.info("检测到匿名访问，跳过用户过滤");
        }

        // 如果 loginUser == null，则说明是匿名访问 → 直接返回 volist
        if (loginUser == null) {
            return voList;
        }

        // --------- 以下是正常登录用户的逻辑 ---------

        SysUser user = loginUser.getUser();
        Long userId = user.getUserId();

        Set<String> roles = permissionService.getRolePermission(user);
        log.info("用户权限：{}",roles);

        if(user.isAdmin()||roles.contains("DISP")){
            return voList;
        }
        List<ElderContactVo> filteredList = voList.stream().filter(
                vo->vo.getElderUser()!=null
                &&vo.getElderUser().getUserId()!=null
                && vo.getElderUser().getUserId().equals(userId))
                .collect(Collectors.toList());
        return filteredList;
    }

    /**
     * 新增老人家属联系人信息
     * 
     * @param elderContact 老人家属联系人信息
     * @return 结果
     */
    @Override
    public int insertElderContact(ElderContact elderContact)
    {
        elderContact.setCreateTime(DateUtils.getNowDate());
        return elderContactMapper.insertElderContact(elderContact);
    }

    /**
     * 修改老人家属联系人信息
     * 
     * @param elderContact 老人家属联系人信息
     * @return 结果
     */
    @Override
    public int updateElderContact(ElderContact elderContact)
    {
        elderContact.setUpdateTime(DateUtils.getNowDate());
        return elderContactMapper.updateElderContact(elderContact);
    }

    /**
     * 批量删除老人家属联系人信息
     * 
     * @param ids 需要删除的老人家属联系人信息主键
     * @return 结果
     */
    @Override
    public int deleteElderContactByIds(Long[] ids)
    {
        return elderContactMapper.deleteElderContactByIds(ids);
    }

    /**
     * 删除老人家属联系人信息信息
     * 
     * @param id 老人家属联系人信息主键
     * @return 结果
     */
    @Override
    public int deleteElderContactById(Long id)
    {
        return elderContactMapper.deleteElderContactById(id);
    }
}
