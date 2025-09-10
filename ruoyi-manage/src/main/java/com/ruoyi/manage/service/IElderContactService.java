package com.ruoyi.manage.service;

import java.util.List;
import com.ruoyi.manage.domain.ElderContact;
import com.ruoyi.manage.domain.vo.ElderContactVo;

/**
 * 老人家属联系人信息Service接口
 * 
 * @author 丁家政
 * @date 2025-09-01
 */
public interface IElderContactService 
{
    /**
     * 查询老人家属联系人信息
     * 
     * @param id 老人家属联系人信息主键
     * @return 老人家属联系人信息
     */
    public ElderContact selectElderContactById(Long id);

    /**
     * 查询老人家属联系人信息列表
     * 
     * @param elderContact 老人家属联系人信息
     * @return 老人家属联系人信息集合
     */
    public List<ElderContact> selectElderContactList(ElderContact elderContact);


    public List<ElderContactVo> selectElderContactListVo(ElderContactVo elderContact);
    /**
     * 新增老人家属联系人信息
     * 
     * @param elderContact 老人家属联系人信息
     * @return 结果
     */
    public int insertElderContact(ElderContact elderContact);

    /**
     * 修改老人家属联系人信息
     * 
     * @param elderContact 老人家属联系人信息
     * @return 结果
     */
    public int updateElderContact(ElderContact elderContact);

    /**
     * 批量删除老人家属联系人信息
     * 
     * @param ids 需要删除的老人家属联系人信息主键集合
     * @return 结果
     */
    public int deleteElderContactByIds(Long[] ids);

    /**
     * 删除老人家属联系人信息信息
     * 
     * @param id 老人家属联系人信息主键
     * @return 结果
     */
    public int deleteElderContactById(Long id);
}
