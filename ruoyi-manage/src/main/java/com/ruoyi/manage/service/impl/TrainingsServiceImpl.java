package com.ruoyi.manage.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.manage.mapper.TrainingsMapper;
import com.ruoyi.manage.domain.Trainings;
import com.ruoyi.manage.service.ITrainingsService;

/**
 * 培训记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
@Service
public class TrainingsServiceImpl implements ITrainingsService 
{
    @Autowired
    private TrainingsMapper trainingsMapper;

    /**
     * 查询培训记录
     * 
     * @param id 培训记录主键
     * @return 培训记录
     */
    @Override
    public Trainings selectTrainingsById(String id)
    {
        return trainingsMapper.selectTrainingsById(id);
    }

    /**
     * 查询培训记录列表
     * 
     * @param trainings 培训记录
     * @return 培训记录
     */
    @Override
    public List<Trainings> selectTrainingsList(Trainings trainings)
    {
        return trainingsMapper.selectTrainingsList(trainings);
    }

    /**
     * 新增培训记录
     * 
     * @param trainings 培训记录
     * @return 结果
     */
    @Override
    public int insertTrainings(Trainings trainings)
    {
        return trainingsMapper.insertTrainings(trainings);
    }

    /**
     * 修改培训记录
     * 
     * @param trainings 培训记录
     * @return 结果
     */
    @Override
    public int updateTrainings(Trainings trainings)
    {
        return trainingsMapper.updateTrainings(trainings);
    }

    /**
     * 批量删除培训记录
     * 
     * @param ids 需要删除的培训记录主键
     * @return 结果
     */
    @Override
    public int deleteTrainingsByIds(String[] ids)
    {
        return trainingsMapper.deleteTrainingsByIds(ids);
    }

    /**
     * 删除培训记录信息
     * 
     * @param id 培训记录主键
     * @return 结果
     */
    @Override
    public int deleteTrainingsById(String id)
    {
        return trainingsMapper.deleteTrainingsById(id);
    }
}
