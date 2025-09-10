package com.ruoyi.manage.service;

import java.util.List;
import com.ruoyi.manage.domain.ElderInfo;
import com.ruoyi.manage.domain.vo.ElderInfoVo;
import com.ruoyi.manage.domain.vo.ElderUserVo;

/**
 * 老人基本信息档案Service接口
 * 
 * @author 丁家政
 * @date 2025-08-27
 */
public interface IElderInfoService 
{
    /**
     * 查询老人基本信息档案
     * 
     * @param id 老人基本信息档案主键
     * @return 老人基本信息档案
     */
    public ElderInfo selectElderInfoById(Long id);

    /**
     * 查询老人基本信息档案列表
     * 
     * @param elderInfo 老人基本信息档案
     * @return 老人基本信息档案集合
     */
    public List<ElderInfo> selectElderInfoList(ElderInfo elderInfo);

    /**
     * 新增老人基本信息档案
     * 
     * @param elderInfo 老人基本信息档案
     * @return 结果
     */
    public int insertElderInfo(ElderInfo elderInfo);

    /**
     * 修改老人基本信息档案
     * 
     * @param elderInfo 老人基本信息档案
     * @return 结果
     */
    public int updateElderInfo(ElderInfo elderInfo);

    /**
     * 批量删除老人基本信息档案
     * 
     * @param ids 需要删除的老人基本信息档案主键集合
     * @return 结果
     */
    public int deleteElderInfoByIds(Long[] ids);

    /**
     * 删除老人基本信息档案信息
     * 
     * @param id 老人基本信息档案主键
     * @return 结果
     */
    public int deleteElderInfoById(Long id);



    List<ElderInfoVo> selectElderInfoWithUserAndRole(String nickName, String address,Integer elderId);


    List<ElderUserVo> selectUsersWithRole102();

    List<ElderUserVo> selectUsersWithRole103();
}
