package com.ruoyi.manage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 物资借还对象 material_borrow
 *
 * @author 丁家政
 * @date 2025-10-20
 */
public class MaterialBorrow extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 物资名称 */
    @Excel(name = "物资名称")
    private String resourceName;

    /** 物资图片的访问路径或URL */
    @Excel(name = "物资图片的访问路径或URL")
    private String materialImage;

    /** 剩余数量 */
    @Excel(name = "剩余数量")
    private Long quantity;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setResourceName(String resourceName)
    {
        this.resourceName = resourceName;
    }

    public String getResourceName()
    {
        return resourceName;
    }

    public void setMaterialImage(String materialImage)
    {
        this.materialImage = materialImage;
    }

    public String getMaterialImage()
    {
        return materialImage;
    }

    public void setQuantity(Long quantity)
    {
        this.quantity = quantity;
    }

    public Long getQuantity()
    {
        return quantity;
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
                .append("resourceName", getResourceName())
                .append("materialImage", getMaterialImage())
                .append("quantity", getQuantity())
                .append("remarks", getRemarks())
                .append("createTime", getCreateTime())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
