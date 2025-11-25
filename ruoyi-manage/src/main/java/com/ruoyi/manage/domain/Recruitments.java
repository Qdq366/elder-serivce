package com.ruoyi.manage.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 招聘信息对象 recruitments
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
public class Recruitments extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 招聘信息ID */
    private String id;

    /** 招聘名称 */
    @Excel(name = "招聘名称")
    private String title;

    /** 招聘内容 */
    @Excel(name = "招聘内容")
    private String content;

    /** 筛选方式 */
    @Excel(name = "筛选方式")
    private String filterMethod;

    /** 投递量 */
    @Excel(name = "投递量")
    private String applicationsCount;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createdAt;

    /** 是否上线：上线/下线 */
    @Excel(name = "是否上线：上线/下线")
    private String isOnline;

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getId() 
    {
        return id;
    }

    public void setTitle(String title) 
    {
        this.title = title;
    }

    public String getTitle() 
    {
        return title;
    }

    public void setContent(String content) 
    {
        this.content = content;
    }

    public String getContent() 
    {
        return content;
    }

    public void setFilterMethod(String filterMethod) 
    {
        this.filterMethod = filterMethod;
    }

    public String getFilterMethod() 
    {
        return filterMethod;
    }

    public void setApplicationsCount(String applicationsCount) 
    {
        this.applicationsCount = applicationsCount;
    }

    public String getApplicationsCount() 
    {
        return applicationsCount;
    }

    public void setCreatedAt(Date createdAt) 
    {
        this.createdAt = createdAt;
    }

    public Date getCreatedAt() 
    {
        return createdAt;
    }

    public void setIsOnline(String isOnline) 
    {
        this.isOnline = isOnline;
    }

    public String getIsOnline() 
    {
        return isOnline;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("title", getTitle())
            .append("content", getContent())
            .append("filterMethod", getFilterMethod())
            .append("applicationsCount", getApplicationsCount())
            .append("createdAt", getCreatedAt())
            .append("isOnline", getIsOnline())
            .toString();
    }
}
