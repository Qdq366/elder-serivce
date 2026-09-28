package com.ruoyi.manage.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 可预约的服务项目维护对象 service_item
 * 
 * @author 丁家政
 * @date 2025-09-05
 */

@ApiModel(value = "ServiceItem", description = "可预约的服务项目实体")
public class ServiceItem extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 服务项目ID */
    @ApiModelProperty("服务项目ID")
    private Long id;

    /** 服务项目名称 */
    @ApiModelProperty(value = "服务项目名称", required = true)
    @Excel(name = "服务项目名称")
    private String itemName;

    /** 服务描述 */
    @ApiModelProperty("服务描述")
    @Excel(name = "服务描述")
    private String description;

    /** 标准服务时长(分钟) */
    @ApiModelProperty("标准服务时长(分钟)")
    @Excel(name = "标准服务时长(分钟)")
    private Long standardDuration;

    /** 是否启用 (0:停用, 1:启用) */
    @ApiModelProperty("是否启用 (0:停用, 1:启用)")
    @Excel(name = "是否启用")
    private Integer isActive;

    /** 服务分类 */
    @ApiModelProperty("服务分类")
    @Excel(name = "服务分类")
    private String category;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setItemName(String itemName) 
    {
        this.itemName = itemName;
    }

    public String getItemName() 
    {
        return itemName;
    }

    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }

    public void setStandardDuration(Long standardDuration) 
    {
        this.standardDuration = standardDuration;
    }

    public Long getStandardDuration() 
    {
        return standardDuration;
    }

    public void setIsActive(Integer isActive) 
    {
        this.isActive = isActive;
    }

    public Integer getIsActive() 
    {
        return isActive;
    }

    public void setCategory(String category) 
    {
        this.category = category;
    }

    public String getCategory() 
    {
        return category;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("itemName", getItemName())
            .append("description", getDescription())
            .append("standardDuration", getStandardDuration())
            .append("isActive", getIsActive())
            .append("category", getCategory())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
