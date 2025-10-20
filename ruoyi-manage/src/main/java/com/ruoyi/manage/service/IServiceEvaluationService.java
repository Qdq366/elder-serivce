package com.ruoyi.manage.service;

import java.util.List;
import com.ruoyi.manage.domain.ServiceEvaluation;

/**
 * 服务满意度评价与记录Service接口
 * 
 * @author ruoyi
 * @date 2025-10-17
 */
public interface IServiceEvaluationService 
{
    /**
     * 查询服务满意度评价与记录
     * 
     * @param id 服务满意度评价与记录主键
     * @return 服务满意度评价与记录
     */
    public ServiceEvaluation selectServiceEvaluationById(Long id);

    /**
     * 查询服务满意度评价与记录列表
     * 
     * @param serviceEvaluation 服务满意度评价与记录
     * @return 服务满意度评价与记录集合
     */
    public List<ServiceEvaluation> selectServiceEvaluationList(ServiceEvaluation serviceEvaluation);

    /**
     * 新增服务满意度评价与记录
     * 
     * @param serviceEvaluation 服务满意度评价与记录
     * @return 结果
     */
    public int insertServiceEvaluation(ServiceEvaluation serviceEvaluation);

    /**
     * 修改服务满意度评价与记录
     * 
     * @param serviceEvaluation 服务满意度评价与记录
     * @return 结果
     */
    public int updateServiceEvaluation(ServiceEvaluation serviceEvaluation);

    /**
     * 批量删除服务满意度评价与记录
     * 
     * @param ids 需要删除的服务满意度评价与记录主键集合
     * @return 结果
     */
    public int deleteServiceEvaluationByIds(Long[] ids);

    /**
     * 删除服务满意度评价与记录信息
     * 
     * @param id 服务满意度评价与记录主键
     * @return 结果
     */
    public int deleteServiceEvaluationById(Long id);
}
