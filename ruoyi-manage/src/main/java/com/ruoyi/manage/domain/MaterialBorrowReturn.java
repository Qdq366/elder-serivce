package com.ruoyi.manage.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 物资借还明细记录对象 material_borrow_return
 *
 * @author 丁家政
 * @date 2025-10-27
 */
public class MaterialBorrowReturn extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 借用时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "借用时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date borrowTime;

    /** 归还时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "归还时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date returnTime;

    /** 归还操作人ID */
    @Excel(name = "归还操作人ID")
    private Long userId;

    /** 对应的借用记录ID */
    @Excel(name = "对应的借用记录ID")
    private Long borrowerId;

    /** 归还数量 */
    @Excel(name = "归还数量")
    private Long returnQuantity;

    /** 是否已归还 */
    @Excel(name = "是否已归还")
    private String isReturned;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setBorrowTime(Date borrowTime)
    {
        this.borrowTime = borrowTime;
    }

    public Date getBorrowTime()
    {
        return borrowTime;
    }

    public void setReturnTime(Date returnTime)
    {
        this.returnTime = returnTime;
    }

    public Date getReturnTime()
    {
        return returnTime;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public Long getUserId()
    {
        return userId;
    }

    public void setBorrowerId(Long borrowerId)
    {
        this.borrowerId = borrowerId;
    }

    public Long getBorrowerId()
    {
        return borrowerId;
    }

    public void setReturnQuantity(Long returnQuantity)
    {
        this.returnQuantity = returnQuantity;
    }

    public Long getReturnQuantity()
    {
        return returnQuantity;
    }

    public void setIsReturned(String isReturned)
    {
        this.isReturned = isReturned;
    }

    public String getIsReturned()
    {
        return isReturned;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("borrowTime", getBorrowTime())
                .append("returnTime", getReturnTime())
                .append("userId", getUserId())
                .append("borrowerId", getBorrowerId())
                .append("createTime", getCreateTime())
                .append("updateTime", getUpdateTime())
                .append("returnQuantity", getReturnQuantity())
                .append("isReturned", getIsReturned())
                .toString();
    }
}
