package com.ruoyi.manage.service;

import java.util.List;
import com.ruoyi.manage.domain.Trainings;

/**
 * 培训记录Service接口
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
public interface ITrainingsService 
{
    /**
     * 查询培训记录
     * 
     * @param id 培训记录主键
     * @return 培训记录
     */
    public Trainings selectTrainingsById(String id);

    /**
     * 查询培训记录列表
     * 
     * @param trainings 培训记录
     * @return 培训记录集合
     */
    public List<Trainings> selectTrainingsList(Trainings trainings);

    /**
     * 新增培训记录
     * 
     * @param trainings 培训记录
     * @return 结果
     */
    public int insertTrainings(Trainings trainings);

    /**
     * 修改培训记录
     * 
     * @param trainings 培训记录
     * @return 结果
     */
    public int updateTrainings(Trainings trainings);

    /**
     * 批量删除培训记录
     * 
     * @param ids 需要删除的培训记录主键集合
     * @return 结果
     */
    public int deleteTrainingsByIds(String[] ids);

    /**
     * 删除培训记录信息
     * 
     * @param id 培训记录主键
     * @return 结果
     */
    public int deleteTrainingsById(String id);
}
