package com.ruoyi.manage.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 应聘记录对象 job_applications
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
public class JobApplications extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 应聘ID */
    private String id;

    /** 关联招聘信息ID */
    private String recruitmentId;

    /** 应聘人姓名 */
    @Excel(name = "应聘人姓名")
    private String name;

    /** 性别 */
    @Excel(name = "性别")
    private String sex;

    /** 手机号 */
    @Excel(name = "手机号")
    private String phone;

    /** 应聘时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "应聘时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date appliedAt;

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getId() 
    {
        return id;
    }

    public void setRecruitmentId(String recruitmentId) 
    {
        this.recruitmentId = recruitmentId;
    }

    public String getRecruitmentId() 
    {
        return recruitmentId;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setSex(String sex) 
    {
        this.sex = sex;
    }

    public String getSex() 
    {
        return sex;
    }

    public void setPhone(String phone) 
    {
        this.phone = phone;
    }

    public String getPhone() 
    {
        return phone;
    }

    public void setAppliedAt(Date appliedAt) 
    {
        this.appliedAt = appliedAt;
    }

    public Date getAppliedAt() 
    {
        return appliedAt;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("recruitmentId", getRecruitmentId())
            .append("name", getName())
            .append("sex", getSex())
            .append("phone", getPhone())
            .append("appliedAt", getAppliedAt())
            .toString();
    }
}
