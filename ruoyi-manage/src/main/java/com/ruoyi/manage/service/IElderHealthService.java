package com.ruoyi.manage.service;

import java.util.List;
import com.ruoyi.manage.domain.ElderHealth;
import com.ruoyi.manage.domain.vo.ElderHealthVo;

/**
 * 老人健康状况登记Service接口
 * 
 * @author 丁家政
 * @date 2025-10-18
 */
public interface IElderHealthService 
{
    /**
     * 查询老人健康状况登记
     * 
     * @param id 老人健康状况登记主键
     * @return 老人健康状况登记
     */
    public ElderHealth selectElderHealthById(Long id);

    /**
     * 查询老人健康状况登记列表
     * 
     * @param elderHealth 老人健康状况登记
     * @return 老人健康状况登记集合
     */
    public List<ElderHealth> selectElderHealthList(ElderHealth elderHealth);

    /**
     * 新增老人健康状况登记
     * 
     * @param elderHealth 老人健康状况登记
     * @return 结果
     */
    public int insertElderHealth(ElderHealth elderHealth);

    /**
     * 修改老人健康状况登记
     * 
     * @param elderHealth 老人健康状况登记
     * @return 结果
     */
    public int updateElderHealth(ElderHealth elderHealth);

    /**
     * 批量删除老人健康状况登记
     * 
     * @param ids 需要删除的老人健康状况登记主键集合
     * @return 结果
     */
    public int deleteElderHealthByIds(Long[] ids);

    /**
     * 删除老人健康状况登记信息
     * 
     * @param id 老人健康状况登记主键
     * @return 结果
     */
    public int deleteElderHealthById(Long id);



    public List<ElderHealthVo> selectElderHealthVo(ElderHealthVo elderHealthVo);
}
