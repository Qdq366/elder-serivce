package com.ruoyi.manage.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 服务人员填写的服务执行详情对象 service_execution
 * 
 * @author 丁家政
 * @date 2025-10-17
 */
public class ServiceExecution extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 执行记录ID */
    private Long id;

    /** 关联的服务任务ID */
    @Excel(name = "关联的服务任务ID")
    private Long taskId;

    /** 关联sys_user表的user_id，标识执行服务的服务人员 */
    @Excel(name = "关联sys_user表的user_id，标识执行服务的服务人员")
    private Long workerId;

    /** 服务执行情况描述 */
    @Excel(name = "服务执行情况描述")
    private String executionDesc;

    /** 服务现场照片URL列表 (json或逗号分隔) */
    @Excel(name = "服务现场照片URL列表 (json或逗号分隔)")
    private String photosUrls;

    /** 服务完成签字确认图片url */
    @Excel(name = "服务完成签字确认图片url")
    private String signatureUrl;

    /** 实际服务完成时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "实际服务完成时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date serviceTime;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setTaskId(Long taskId) 
    {
        this.taskId = taskId;
    }

    public Long getTaskId() 
    {
        return taskId;
    }

    public void setWorkerId(Long workerId) 
    {
        this.workerId = workerId;
    }

    public Long getWorkerId() 
    {
        return workerId;
    }

    public void setExecutionDesc(String executionDesc) 
    {
        this.executionDesc = executionDesc;
    }

    public String getExecutionDesc() 
    {
        return executionDesc;
    }

    public void setPhotosUrls(String photosUrls) 
    {
        this.photosUrls = photosUrls;
    }

    public String getPhotosUrls() 
    {
        return photosUrls;
    }

    public void setSignatureUrl(String signatureUrl) 
    {
        this.signatureUrl = signatureUrl;
    }

    public String getSignatureUrl() 
    {
        return signatureUrl;
    }

    public void setServiceTime(Date serviceTime) 
    {
        this.serviceTime = serviceTime;
    }

    public Date getServiceTime() 
    {
        return serviceTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("taskId", getTaskId())
            .append("workerId", getWorkerId())
            .append("executionDesc", getExecutionDesc())
            .append("photosUrls", getPhotosUrls())
            .append("signatureUrl", getSignatureUrl())
            .append("serviceTime", getServiceTime())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
