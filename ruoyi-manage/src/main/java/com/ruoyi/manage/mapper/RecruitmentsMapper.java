package com.ruoyi.manage.mapper;

import java.util.List;
import com.ruoyi.manage.domain.Recruitments;

/**
 * 招聘信息Mapper接口
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
public interface RecruitmentsMapper 
{
    /**
     * 查询招聘信息
     * 
     * @param id 招聘信息主键
     * @return 招聘信息
     */
    public Recruitments selectRecruitmentsById(String id);

    /**
     * 查询招聘信息列表
     * 
     * @param recruitments 招聘信息
     * @return 招聘信息集合
     */
    public List<Recruitments> selectRecruitmentsList(Recruitments recruitments);

    /**
     * 新增招聘信息
     * 
     * @param recruitments 招聘信息
     * @return 结果
     */
    public int insertRecruitments(Recruitments recruitments);

    /**
     * 修改招聘信息
     * 
     * @param recruitments 招聘信息
     * @return 结果
     */
    public int updateRecruitments(Recruitments recruitments);

    /**
     * 删除招聘信息
     * 
     * @param id 招聘信息主键
     * @return 结果
     */
    public int deleteRecruitmentsById(String id);

    /**
     * 批量删除招聘信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteRecruitmentsByIds(String[] ids);
}
