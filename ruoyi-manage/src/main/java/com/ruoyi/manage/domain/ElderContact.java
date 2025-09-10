package com.ruoyi.manage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 老人家属联系人信息对象 elder_contact
 * 
 * @author 丁家政
 * @date 2025-09-01
 */
public class ElderContact extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 联系人ID */
    private Long id;

    /** 关联sys_user表的user_id，标识老人 */
    @Excel(name = "关联sys_user表的user_id，标识老人")
    private Long elderId;

    /** 关联sys_user表的user_id，标识家属 */
    @Excel(name = "关联sys_user表的user_id，标识家属")
    private Long familyId;

    /** 与老人关系 */
    @Excel(name = "与老人关系")
    private String relationship;

    /** 是否为主要联系人 (0:否, 1:是) */
    @Excel(name = "是否为主要联系人 (0:否, 1:是)")
    private Integer isPrimaryContact;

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

    public void setElderId(Long elderId) 
    {
        this.elderId = elderId;
    }

    public Long getElderId() 
    {
        return elderId;
    }

    public void setFamilyId(Long familyId) 
    {
        this.familyId = familyId;
    }

    public Long getFamilyId() 
    {
        return familyId;
    }

    public void setRelationship(String relationship) 
    {
        this.relationship = relationship;
    }

    public String getRelationship() 
    {
        return relationship;
    }

    public void setIsPrimaryContact(Integer isPrimaryContact) 
    {
        this.isPrimaryContact = isPrimaryContact;
    }

    public Integer getIsPrimaryContact() 
    {
        return isPrimaryContact;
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
            .append("elderId", getElderId())
            .append("familyId", getFamilyId())
            .append("relationship", getRelationship())
            .append("isPrimaryContact", getIsPrimaryContact())
            .append("remarks", getRemarks())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
