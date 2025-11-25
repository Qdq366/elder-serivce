package com.ruoyi.manage.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 培训记录对象 trainings
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
public class Trainings extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 培训ID */
    private String id;

    /** 培训人 */
    @Excel(name = "培训人")
    private String trainer;

    /** 培训日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "培训日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date trainingDate;

    /** 培训性质 */
    @Excel(name = "培训性质")
    private String nature;

    /** 培训场地 */
    @Excel(name = "培训场地")
    private String venue;

    /** 是否已培训 */
    @Excel(name = "是否已培训")
    private String isTrained;

    /** $column.columnComment */
    private Date createdAt;

    /** $column.columnComment */
    private Date updatedAt;

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getId() 
    {
        return id;
    }

    public void setTrainer(String trainer) 
    {
        this.trainer = trainer;
    }

    public String getTrainer() 
    {
        return trainer;
    }

    public void setTrainingDate(Date trainingDate) 
    {
        this.trainingDate = trainingDate;
    }

    public Date getTrainingDate() 
    {
        return trainingDate;
    }

    public void setNature(String nature) 
    {
        this.nature = nature;
    }

    public String getNature() 
    {
        return nature;
    }

    public void setVenue(String venue) 
    {
        this.venue = venue;
    }

    public String getVenue() 
    {
        return venue;
    }

    public void setIsTrained(String isTrained) 
    {
        this.isTrained = isTrained;
    }

    public String getIsTrained() 
    {
        return isTrained;
    }

    public void setCreatedAt(Date createdAt) 
    {
        this.createdAt = createdAt;
    }

    public Date getCreatedAt() 
    {
        return createdAt;
    }

    public void setUpdatedAt(Date updatedAt) 
    {
        this.updatedAt = updatedAt;
    }

    public Date getUpdatedAt() 
    {
        return updatedAt;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("trainer", getTrainer())
            .append("trainingDate", getTrainingDate())
            .append("nature", getNature())
            .append("venue", getVenue())
            .append("isTrained", getIsTrained())
            .append("createdAt", getCreatedAt())
            .append("updatedAt", getUpdatedAt())
            .toString();
    }
}
