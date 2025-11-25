package com.ruoyi.manage.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.manage.mapper.ServiceEvaluationMapper;
import com.ruoyi.manage.domain.ServiceEvaluation;
import com.ruoyi.manage.service.IServiceEvaluationService;

/**
 * 服务满意度评价与记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-10-17
 */
@Slf4j
@Service
public class ServiceEvaluationServiceImpl implements IServiceEvaluationService 
{
    @Autowired
    private ServiceEvaluationMapper serviceEvaluationMapper;

    /**
     * 查询服务满意度评价与记录
     * 
     * @param id 服务满意度评价与记录主键
     * @return 服务满意度评价与记录
     */
    @Override
    public ServiceEvaluation selectServiceEvaluationById(Long id)
    {
        return serviceEvaluationMapper.selectServiceEvaluationById(id);
    }

    /**
     * 查询服务满意度评价与记录列表
     * 
     * @param serviceEvaluation 服务满意度评价与记录
     * @return 服务满意度评价与记录
     */
    @Override
    public List<ServiceEvaluation> selectServiceEvaluationList(ServiceEvaluation serviceEvaluation)
    {
        List<ServiceEvaluation> list = serviceEvaluationMapper.selectServiceEvaluationList(serviceEvaluation);
        log.info("查询结果：{}", list);
        return list;
    }

    /**
     * 新增服务满意度评价与记录
     * 
     * @param serviceEvaluation 服务满意度评价与记录
     * @return 结果
     */
    @Override
    public int insertServiceEvaluation(ServiceEvaluation serviceEvaluation)
    {
        serviceEvaluation.setCreateTime(DateUtils.getNowDate());
        return serviceEvaluationMapper.insertServiceEvaluation(serviceEvaluation);
    }

    /**
     * 修改服务满意度评价与记录
     * 
     * @param serviceEvaluation 服务满意度评价与记录
     * @return 结果
     */
    @Override
    public int updateServiceEvaluation(ServiceEvaluation serviceEvaluation)
    {
        serviceEvaluation.setUpdateTime(DateUtils.getNowDate());
        return serviceEvaluationMapper.updateServiceEvaluation(serviceEvaluation);
    }

    /**
     * 批量删除服务满意度评价与记录
     * 
     * @param ids 需要删除的服务满意度评价与记录主键
     * @return 结果
     */
    @Override
    public int deleteServiceEvaluationByIds(Long[] ids)
    {
        return serviceEvaluationMapper.deleteServiceEvaluationByIds(ids);
    }

    /**
     * 删除服务满意度评价与记录信息
     * 
     * @param id 服务满意度评价与记录主键
     * @return 结果
     */
    @Override
    public int deleteServiceEvaluationById(Long id)
    {
        return serviceEvaluationMapper.deleteServiceEvaluationById(id);
    }
}
