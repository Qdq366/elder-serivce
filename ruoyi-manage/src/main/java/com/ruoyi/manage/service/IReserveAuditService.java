package com.ruoyi.manage.service;

import java.util.List;
import com.ruoyi.manage.domain.ReserveAudit;

/**
 * 预约申请审核Service接口
 * 
 * @author 丁家政
 * @date 2025-09-10
 */
public interface IReserveAuditService 
{
    /**
     * 查询预约申请审核
     * 
     * @param id 预约申请审核主键
     * @return 预约申请审核
     */
    public ReserveAudit selectReserveAuditById(Long id);

    /**
     * 查询预约申请审核列表
     * 
     * @param reserveAudit 预约申请审核
     * @return 预约申请审核集合
     */
    public List<ReserveAudit> selectReserveAuditList(ReserveAudit reserveAudit);

    /**
     * 新增预约申请审核
     * 
     * @param reserveAudit 预约申请审核
     * @return 结果
     */
    public int insertReserveAudit(ReserveAudit reserveAudit);

    /**
     * 修改预约申请审核
     * 
     * @param reserveAudit 预约申请审核
     * @return 结果
     */
    public int updateReserveAudit(ReserveAudit reserveAudit);

    /**
     * 批量删除预约申请审核
     * 
     * @param ids 需要删除的预约申请审核主键集合
     * @return 结果
     */
    public int deleteReserveAuditByIds(Long[] ids);

    /**
     * 删除预约申请审核信息
     * 
     * @param id 预约申请审核主键
     * @return 结果
     */
    public int deleteReserveAuditById(Long id);
}
