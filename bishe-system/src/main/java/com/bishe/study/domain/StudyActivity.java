package com.bishe.study.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.bishe.common.core.domain.BaseEntity;

/**
 * 校园活动-活动
 */
public class StudyActivity extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 活动ID */
    private Long activityId;

    /** 分类ID */
    private Long categoryId;

    /** 积分规则ID */
    private Long ruleId;

    /** 分类名称 */
    private String categoryName;

    /** 规则名称 */
    private String ruleName;

    /** 活动标题 */
    private String title;

    /** 活动内容 */
    private String content;

    /** 活动地点 */
    private String location;

    /** 纬度 */
    private BigDecimal latitude;

    /** 经度 */
    private BigDecimal longitude;

    /** 签到范围(米) */
    private Integer radius;

    /** 活动开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    /** 活动结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /** 签到开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date signStartTime;

    /** 签到结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date signEndTime;

    /** 基础积分 */
    private BigDecimal creditPoints;

    /** 签到码 */
    private String signCode;

    /** 状态（0待审核 1已通过 2已驳回 3已结束） */
    private String status;

    /** 推荐（0否 1是） */
    private String recommend;

    /** 置顶（N否 Y是） */
    private String recommendTop;

    /** 推荐排序 */
    private Integer recommendSort;

    /** 报名上限(0不限) */
    private Integer capacity;

    /** 已报名人数 */
    private Integer signupCount;

    /** 审核人 */
    private String auditBy;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date auditTime;

    /** 审核备注 */
    private String auditRemark;

    public Long getActivityId()
    {
        return activityId;
    }

    public void setActivityId(Long activityId)
    {
        this.activityId = activityId;
    }

    public Long getCategoryId()
    {
        return categoryId;
    }

    public void setCategoryId(Long categoryId)
    {
        this.categoryId = categoryId;
    }

    public Long getRuleId()
    {
        return ruleId;
    }

    public void setRuleId(Long ruleId)
    {
        this.ruleId = ruleId;
    }

    public String getCategoryName()
    {
        return categoryName;
    }

    public void setCategoryName(String categoryName)
    {
        this.categoryName = categoryName;
    }

    public String getRuleName()
    {
        return ruleName;
    }

    public void setRuleName(String ruleName)
    {
        this.ruleName = ruleName;
    }

    public String getTitle()
    {
        return title;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }

    public String getContent()
    {
        return content;
    }

    public void setContent(String content)
    {
        this.content = content;
    }

    public String getLocation()
    {
        return location;
    }

    public void setLocation(String location)
    {
        this.location = location;
    }

    public BigDecimal getLatitude()
    {
        return latitude;
    }

    public void setLatitude(BigDecimal latitude)
    {
        this.latitude = latitude;
    }

    public BigDecimal getLongitude()
    {
        return longitude;
    }

    public void setLongitude(BigDecimal longitude)
    {
        this.longitude = longitude;
    }

    public Integer getRadius()
    {
        return radius;
    }

    public void setRadius(Integer radius)
    {
        this.radius = radius;
    }

    public Date getStartTime()
    {
        return startTime;
    }

    public void setStartTime(Date startTime)
    {
        this.startTime = startTime;
    }

    public Date getEndTime()
    {
        return endTime;
    }

    public void setEndTime(Date endTime)
    {
        this.endTime = endTime;
    }

    public Date getSignStartTime()
    {
        return signStartTime;
    }

    public void setSignStartTime(Date signStartTime)
    {
        this.signStartTime = signStartTime;
    }

    public Date getSignEndTime()
    {
        return signEndTime;
    }

    public void setSignEndTime(Date signEndTime)
    {
        this.signEndTime = signEndTime;
    }

    public BigDecimal getCreditPoints()
    {
        return creditPoints;
    }

    public void setCreditPoints(BigDecimal creditPoints)
    {
        this.creditPoints = creditPoints;
    }

    public String getSignCode()
    {
        return signCode;
    }

    public void setSignCode(String signCode)
    {
        this.signCode = signCode;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getRecommend()
    {
        return recommend;
    }

    public void setRecommend(String recommend)
    {
        this.recommend = recommend;
    }

    public String getRecommendTop()
    {
        return recommendTop;
    }

    public void setRecommendTop(String recommendTop)
    {
        this.recommendTop = recommendTop;
    }

    public Integer getRecommendSort()
    {
        return recommendSort;
    }

    public void setRecommendSort(Integer recommendSort)
    {
        this.recommendSort = recommendSort;
    }

    public Integer getCapacity()
    {
        return capacity;
    }

    public void setCapacity(Integer capacity)
    {
        this.capacity = capacity;
    }

    public Integer getSignupCount()
    {
        return signupCount;
    }

    public void setSignupCount(Integer signupCount)
    {
        this.signupCount = signupCount;
    }

    public String getAuditBy()
    {
        return auditBy;
    }

    public void setAuditBy(String auditBy)
    {
        this.auditBy = auditBy;
    }

    public Date getAuditTime()
    {
        return auditTime;
    }

    public void setAuditTime(Date auditTime)
    {
        this.auditTime = auditTime;
    }

    public String getAuditRemark()
    {
        return auditRemark;
    }

    public void setAuditRemark(String auditRemark)
    {
        this.auditRemark = auditRemark;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("activityId", getActivityId())
            .append("categoryId", getCategoryId())
            .append("ruleId", getRuleId())
            .append("categoryName", getCategoryName())
            .append("ruleName", getRuleName())
            .append("title", getTitle())
            .append("content", getContent())
            .append("location", getLocation())
            .append("latitude", getLatitude())
            .append("longitude", getLongitude())
            .append("radius", getRadius())
            .append("startTime", getStartTime())
            .append("endTime", getEndTime())
            .append("signStartTime", getSignStartTime())
            .append("signEndTime", getSignEndTime())
            .append("creditPoints", getCreditPoints())
            .append("signCode", getSignCode())
            .append("status", getStatus())
            .append("recommend", getRecommend())
            .append("recommendTop", getRecommendTop())
            .append("recommendSort", getRecommendSort())
            .append("capacity", getCapacity())
            .append("signupCount", getSignupCount())
            .append("auditBy", getAuditBy())
            .append("auditTime", getAuditTime())
            .append("auditRemark", getAuditRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
