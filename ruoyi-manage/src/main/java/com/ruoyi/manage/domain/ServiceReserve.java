package com.ruoyi.manage.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 服务预约申请与记录对象 service_reserve
 * 
 * @author 丁家政
 * @date 2025-09-05
 */
public class ServiceReserve extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 预约ID */
    private Long id;

    /** 老人ID */
    @Excel(name = "老人ID")
    private Long elderId;

    /** 服务项目ID */
    @Excel(name = "服务项目ID")
    private Long itemId;

    /** 期望服务日期 */
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", timezone = "UTC")
    @Excel(name = "期望服务日期", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date reserveTime;

    /** 预约备注 */
    @Excel(name = "预约备注")
    private String remarks;

    /** 预约状态 */
    @Excel(name = "预约状态")
    private String reserveStatus;

    public Long getAuditId() {
        return auditId;
    }

    public void setAuditId(Long auditId) {
        this.auditId = auditId;
    }

    /** sys_id标识调度员 */
    @Excel(name = "sys_id标识调度员")
    private Long auditId;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date auditTime;

    /** 审核意见 */
    @Excel(name = "审核意见")
    private String auditOpinion;



    public String getAuditOpinion() {
        return auditOpinion;
    }

    public void setAuditOpinion(String auditOpinion) {
        this.auditOpinion = auditOpinion;
    }

    public Date getAuditTime() {
        return auditTime;
    }

    public void setAuditTime(Date auditTime) {
        this.auditTime = auditTime;
    }

    public Long getElderInfoId() {
        return elderInfoId;
    }

    public void setElderInfoId(Long elderInfoId) {
        this.elderInfoId = elderInfoId;
    }

    @Excel(name = "老人信息档案ID")
    private Long elderInfoId;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setElderId(Long elderId) 
    {
        this.elderId = elderId;
    }

    public Long getElderId() 
    {
        return elderId;
    }

    public void setItemId(Long itemId) 
    {
        this.itemId = itemId;
    }

    public Long getItemId() 
    {
        return itemId;
    }

    public void setReserveTime(Date reserveTime)
    {
        this.reserveTime = reserveTime;
    }

    public Date getReserveTime()
    {
        return reserveTime;
    }

    public void setRemarks(String remarks) 
    {
        this.remarks = remarks;
    }

    public String getRemarks() 
    {
        return remarks;
    }

    public void setReserveStatus(String reserveStatus) 
    {
        this.reserveStatus = reserveStatus;
    }

    public String getReserveStatus() 
    {
        return reserveStatus;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("elderId", getElderId())
            .append("itemId", getItemId())
            .append("reserveTime", getReserveTime())
            .append("remarks", getRemarks())
            .append("reserveStatus", getReserveStatus())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
