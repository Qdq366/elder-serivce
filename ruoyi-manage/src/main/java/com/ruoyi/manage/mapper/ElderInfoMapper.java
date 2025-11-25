package com.ruoyi.manage.mapper;

import java.util.List;
import com.ruoyi.manage.domain.ElderInfo;
import com.ruoyi.manage.domain.vo.ElderInfoVo;
import com.ruoyi.manage.domain.vo.ElderUserVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * 老人基本信息档案Mapper接口
 * 
 * @author 丁家政
 * @date 2025-08-27
 */
@Mapper
public interface ElderInfoMapper 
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
     * 删除老人基本信息档案
     * 
     * @param id 老人基本信息档案主键
     * @return 结果
     */
    public int deleteElderInfoById(Long id);

    /**
     * 批量删除老人基本信息档案
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteElderInfoByIds(Long[] ids);


    List<ElderInfoVo> selectElderInfoWithUserAndRole(@Param("nickName") String nickName,
                                                     @Param("address") String address,
                                                     @Param("elderId") Integer elderId,
                                                     @Param("userId") Long userId);


    List<ElderUserVo> selectUsersWithRole102();

    List<ElderUserVo> selectUsersWithRole103();
}
