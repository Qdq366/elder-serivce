package com.ruoyi.manage.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.manage.domain.vo.ElderHealthVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.manage.mapper.ElderHealthMapper;
import com.ruoyi.manage.domain.ElderHealth;
import com.ruoyi.manage.service.IElderHealthService;

/**
 * 老人健康状况登记Service业务层处理
 * 
 * @author 丁家政
 * @date 2025-10-18
 */
@Service
public class ElderHealthServiceImpl implements IElderHealthService 
{
    @Autowired
    private ElderHealthMapper elderHealthMapper;

    /**
     * 查询老人健康状况登记
     * 
     * @param id 老人健康状况登记主键
     * @return 老人健康状况登记
     */
    @Override
    public ElderHealth selectElderHealthById(Long id)
    {
        return elderHealthMapper.selectElderHealthById(id);
    }

    /**
     * 查询老人健康状况登记列表
     * 
     * @param elderHealth 老人健康状况登记
     * @return 老人健康状况登记
     */
    @Override
    public List<ElderHealth> selectElderHealthList(ElderHealth elderHealth)
    {
        return elderHealthMapper.selectElderHealthList(elderHealth);
    }

    /**
     * 新增老人健康状况登记
     * 
     * @param elderHealth 老人健康状况登记
     * @return 结果
     */
    @Override
    public int insertElderHealth(ElderHealth elderHealth)
    {
        elderHealth.setCreateTime(DateUtils.getNowDate());
        return elderHealthMapper.insertElderHealth(elderHealth);
    }

    /**
     * 修改老人健康状况登记
     * 
     * @param elderHealth 老人健康状况登记
     * @return 结果
     */
    @Override
    public int updateElderHealth(ElderHealth elderHealth)
    {
        elderHealth.setUpdateTime(DateUtils.getNowDate());
        return elderHealthMapper.updateElderHealth(elderHealth);
    }

    /**
     * 批量删除老人健康状况登记
     * 
     * @param ids 需要删除的老人健康状况登记主键
     * @return 结果
     */
    @Override
    public int deleteElderHealthByIds(Long[] ids)
    {
        return elderHealthMapper.deleteElderHealthByIds(ids);
    }

    /**
     * 删除老人健康状况登记信息
     * 
     * @param id 老人健康状况登记主键
     * @return 结果
     */
    @Override
    public int deleteElderHealthById(Long id)
    {
        return elderHealthMapper.deleteElderHealthById(id);
    }


    public List<ElderHealthVo> selectElderHealthVo(ElderHealthVo elderHealthVo){
        return elderHealthMapper.selectElderHealthVo(elderHealthVo);
    }
}
