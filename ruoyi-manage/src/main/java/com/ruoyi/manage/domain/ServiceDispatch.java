package com.ruoyi.manage.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 服务人员的派单与分发对象 service_dispatch
 * 
 * @author 丁家政
 * @date 2025-10-15
 */
public class ServiceDispatch extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 派工单ID */
    private Long id;

    /** 关联的服务预约ID */
    private Long reserveId;

    /** 关联sys_user表的user_id，标识派单人(调度员) */
    private Long dispatcherId;

    /** 关联sys_user表的user_id，标识被指派的服务人员 */
    private Long workerId;

    /** 派单时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "派单时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date dispatchTime;

    /** 派工单状态 (已派单, 服务中, 已完成, 已取消) */
    @Excel(name = "派工单状态 (已派单, 服务中, 已完成, 已取消)")
    private String dispatchStatus;

    /** 派单备注 */
    @Excel(name = "派单备注")
    private String remarks;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setReserveId(Long reserveId) 
    {
        this.reserveId = reserveId;
    }

    public Long getReserveId() 
    {
        return reserveId;
    }

    public void setDispatcherId(Long dispatcherId) 
    {
        this.dispatcherId = dispatcherId;
    }

    public Long getDispatcherId() 
    {
        return dispatcherId;
    }

    public void setWorkerId(Long workerId) 
    {
        this.workerId = workerId;
    }

    public Long getWorkerId() 
    {
        return workerId;
    }

    public void setDispatchTime(Date dispatchTime) 
    {
        this.dispatchTime = dispatchTime;
    }

    public Date getDispatchTime() 
    {
        return dispatchTime;
    }

    public void setDispatchStatus(String dispatchStatus) 
    {
        this.dispatchStatus = dispatchStatus;
    }

    public String getDispatchStatus() 
    {
        return dispatchStatus;
    }

    public void setRemarks(String remarks) 
    {
        this.remarks = remarks;
    }

    public String getRemarks() 
    {
        return remarks;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("reserveId", getReserveId())
            .append("dispatcherId", getDispatcherId())
            .append("workerId", getWorkerId())
            .append("dispatchTime", getDispatchTime())
            .append("dispatchStatus", getDispatchStatus())
            .append("remarks", getRemarks())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
