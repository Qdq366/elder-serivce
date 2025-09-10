package com.ruoyi.manage.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.manage.mapper.ReserveAuditMapper;
import com.ruoyi.manage.domain.ReserveAudit;
import com.ruoyi.manage.service.IReserveAuditService;

/**
 * 预约申请审核Service业务层处理
 * 
 * @author 丁家政
 * @date 2025-09-10
 */
@Service
public class ReserveAuditServiceImpl implements IReserveAuditService 
{
    @Autowired
    private ReserveAuditMapper reserveAuditMapper;

    /**
     * 查询预约申请审核
     * 
     * @param id 预约申请审核主键
     * @return 预约申请审核
     */
    @Override
    public ReserveAudit selectReserveAuditById(Long id)
    {
        return reserveAuditMapper.selectReserveAuditById(id);
    }

    /**
     * 查询预约申请审核列表
     * 
     * @param reserveAudit 预约申请审核
     * @return 预约申请审核
     */
    @Override
    public List<ReserveAudit> selectReserveAuditList(ReserveAudit reserveAudit)
    {
        return reserveAuditMapper.selectReserveAuditList(reserveAudit);
    }

    /**
     * 新增预约申请审核
     * 
     * @param reserveAudit 预约申请审核
     * @return 结果
     */
    @Override
    public int insertReserveAudit(ReserveAudit reserveAudit)
    {
        reserveAudit.setCreateTime(DateUtils.getNowDate());
        return reserveAuditMapper.insertReserveAudit(reserveAudit);
    }

    /**
     * 修改预约申请审核
     * 
     * @param reserveAudit 预约申请审核
     * @return 结果
     */
    @Override
    public int updateReserveAudit(ReserveAudit reserveAudit)
    {
        reserveAudit.setUpdateTime(DateUtils.getNowDate());
        return reserveAuditMapper.updateReserveAudit(reserveAudit);
    }

    /**
     * 批量删除预约申请审核
     * 
     * @param ids 需要删除的预约申请审核主键
     * @return 结果
     */
    @Override
    public int deleteReserveAuditByIds(Long[] ids)
    {
        return reserveAuditMapper.deleteReserveAuditByIds(ids);
    }

    /**
     * 删除预约申请审核信息
     * 
     * @param id 预约申请审核主键
     * @return 结果
     */
    @Override
    public int deleteReserveAuditById(Long id)
    {
        return reserveAuditMapper.deleteReserveAuditById(id);
    }
}
