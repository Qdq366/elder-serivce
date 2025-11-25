package com.ruoyi.manage.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.manage.mapper.RecruitmentsMapper;
import com.ruoyi.manage.domain.Recruitments;
import com.ruoyi.manage.service.IRecruitmentsService;

/**
 * 招聘信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
@Service
public class RecruitmentsServiceImpl implements IRecruitmentsService 
{
    @Autowired
    private RecruitmentsMapper recruitmentsMapper;

    /**
     * 查询招聘信息
     * 
     * @param id 招聘信息主键
     * @return 招聘信息
     */
    @Override
    public Recruitments selectRecruitmentsById(String id)
    {
        return recruitmentsMapper.selectRecruitmentsById(id);
    }

    /**
     * 查询招聘信息列表
     * 
     * @param recruitments 招聘信息
     * @return 招聘信息
     */
    @Override
    public List<Recruitments> selectRecruitmentsList(Recruitments recruitments)
    {
        return recruitmentsMapper.selectRecruitmentsList(recruitments);
    }

    /**
     * 新增招聘信息
     * 
     * @param recruitments 招聘信息
     * @return 结果
     */
    @Override
    public int insertRecruitments(Recruitments recruitments)
    {
        return recruitmentsMapper.insertRecruitments(recruitments);
    }

    /**
     * 修改招聘信息
     * 
     * @param recruitments 招聘信息
     * @return 结果
     */
    @Override
    public int updateRecruitments(Recruitments recruitments)
    {
        return recruitmentsMapper.updateRecruitments(recruitments);
    }

    /**
     * 批量删除招聘信息
     * 
     * @param ids 需要删除的招聘信息主键
     * @return 结果
     */
    @Override
    public int deleteRecruitmentsByIds(String[] ids)
    {
        return recruitmentsMapper.deleteRecruitmentsByIds(ids);
    }

    /**
     * 删除招聘信息信息
     * 
     * @param id 招聘信息主键
     * @return 结果
     */
    @Override
    public int deleteRecruitmentsById(String id)
    {
        return recruitmentsMapper.deleteRecruitmentsById(id);
    }
}
