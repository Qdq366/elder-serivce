package com.ruoyi.manage.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 老人健康状况登记对象 elder_health
 * 
 * @author 丁家政
 * @date 2025-10-18
 */
public class ElderHealth extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 健康记录ID */
    private Long id;

    /** 关联sys_user表的user_id，标识老人 */
    @Excel(name = "关联sys_user表的user_id，标识老人")
    private Long elderId;

    /** 记录日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "记录日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date recordDate;

    /** 健康状况 (1:健康, 2:一般, 3:较差, 4:病重) */
    @Excel(name = "健康状况 (1:健康, 2:一般, 3:较差, 4:病重)")
    private Long healthStatus;

    /** 病史 */
    @Excel(name = "病史")
    private String medicalHistory;

    /** 当前用药 */
    @Excel(name = "当前用药")
    private String currentMedication;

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

    public void setRecordDate(Date recordDate) 
    {
        this.recordDate = recordDate;
    }

    public Date getRecordDate() 
    {
        return recordDate;
    }

    public void setHealthStatus(Long healthStatus) 
    {
        this.healthStatus = healthStatus;
    }

    public Long getHealthStatus() 
    {
        return healthStatus;
    }

    public void setMedicalHistory(String medicalHistory) 
    {
        this.medicalHistory = medicalHistory;
    }

    public String getMedicalHistory() 
    {
        return medicalHistory;
    }

    public void setCurrentMedication(String currentMedication) 
    {
        this.currentMedication = currentMedication;
    }

    public String getCurrentMedication() 
    {
        return currentMedication;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("elderId", getElderId())
            .append("recordDate", getRecordDate())
            .append("healthStatus", getHealthStatus())
            .append("medicalHistory", getMedicalHistory())
            .append("currentMedication", getCurrentMedication())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
