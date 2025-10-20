package com.ruoyi.manage.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 服务满意度评价与记录对象 service_evaluation
 * 
 * @author ruoyi
 * @date 2025-10-17
 */
public class ServiceEvaluation extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 评价ID */
    private Long id;

    /** 关联的服务任务ID */
    private Long taskId;

    /** 关联sys_user表的user_id，标识评价人(老人或家属) */
    private Long evaluatorId;

    /** 评分 (例如 1-5分) */
    @Excel(name = "评分 (例如 1-5分)")
    private Long score;

    /** 评价内容 */
    @Excel(name = "评价内容")
    private String content;

    /** 评价状态 (1:正常, 2:差评待处理, 3:已处理) */
    @Excel(name = "评价状态 (1:正常, 2:差评待处理, 3:已处理)")
    private String evaluationStatus;

    /** 关联sys_user表的user_id，标识差评处理人 */
    private Long handlerId;

    /** 差评处理结果 */
    @Excel(name = "差评处理结果")
    private String handleResult;

    /** 差评处理时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "差评处理时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date handleTime;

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

    public void setEvaluatorId(Long evaluatorId) 
    {
        this.evaluatorId = evaluatorId;
    }

    public Long getEvaluatorId() 
    {
        return evaluatorId;
    }

    public void setScore(Long score) 
    {
        this.score = score;
    }

    public Long getScore() 
    {
        return score;
    }

    public void setContent(String content) 
    {
        this.content = content;
    }

    public String getContent() 
    {
        return content;
    }

    public void setEvaluationStatus(String evaluationStatus) 
    {
        this.evaluationStatus = evaluationStatus;
    }

    public String getEvaluationStatus() 
    {
        return evaluationStatus;
    }

    public void setHandlerId(Long handlerId) 
    {
        this.handlerId = handlerId;
    }

    public Long getHandlerId() 
    {
        return handlerId;
    }

    public void setHandleResult(String handleResult) 
    {
        this.handleResult = handleResult;
    }

    public String getHandleResult() 
    {
        return handleResult;
    }

    public void setHandleTime(Date handleTime) 
    {
        this.handleTime = handleTime;
    }

    public Date getHandleTime() 
    {
        return handleTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("taskId", getTaskId())
            .append("evaluatorId", getEvaluatorId())
            .append("score", getScore())
            .append("content", getContent())
            .append("evaluationStatus", getEvaluationStatus())
            .append("handlerId", getHandlerId())
            .append("handleResult", getHandleResult())
            .append("handleTime", getHandleTime())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
