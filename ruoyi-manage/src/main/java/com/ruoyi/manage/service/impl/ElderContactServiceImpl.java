package com.ruoyi.manage.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.manage.domain.vo.ElderContactVo;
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
@Service
public class ElderContactServiceImpl implements IElderContactService 
{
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
        return elderContactMapper.selectElderContactListVo(elderContact);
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
