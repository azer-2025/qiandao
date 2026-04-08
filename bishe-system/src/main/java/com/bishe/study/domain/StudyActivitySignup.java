package com.bishe.study.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.bishe.common.core.domain.BaseEntity;

/**
 * 校园活动-报名记录
 */
public class StudyActivitySignup extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 报名ID */
    private Long signupId;

    /** 活动ID */
    private Long activityId;

    /** 用户ID */
    private Long userId;

    /** 用户账号 */
    private String userName;

    /** 活动标题 */
    private String activityTitle;

    /** 活动地点 */
    private String activityLocation;

    /** 活动开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date activityStartTime;

    /** 活动结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date activityEndTime;

    /** 活动积分 */
    private BigDecimal activityPoints;

    /** 状态（0已报名 1已取消） */
    private String status;

    /** 报名时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date signupTime;

    /** 签到码 */
    private String signCode;

    public Long getSignupId()
    {
        return signupId;
    }

    public void setSignupId(Long signupId)
    {
        this.signupId = signupId;
    }

    public Long getActivityId()
    {
        return activityId;
    }

    public void setActivityId(Long activityId)
    {
        this.activityId = activityId;
    }

    public Long getUserId()
    {
        return userId;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public String getUserName()
    {
        return userName;
    }

    public void setUserName(String userName)
    {
        this.userName = userName;
    }

    public String getActivityTitle()
    {
        return activityTitle;
    }

    public void setActivityTitle(String activityTitle)
    {
        this.activityTitle = activityTitle;
    }

    public String getActivityLocation()
    {
        return activityLocation;
    }

    public void setActivityLocation(String activityLocation)
    {
        this.activityLocation = activityLocation;
    }

    public Date getActivityStartTime()
    {
        return activityStartTime;
    }

    public void setActivityStartTime(Date activityStartTime)
    {
        this.activityStartTime = activityStartTime;
    }

    public Date getActivityEndTime()
    {
        return activityEndTime;
    }

    public void setActivityEndTime(Date activityEndTime)
    {
        this.activityEndTime = activityEndTime;
    }

    public BigDecimal getActivityPoints()
    {
        return activityPoints;
    }

    public void setActivityPoints(BigDecimal activityPoints)
    {
        this.activityPoints = activityPoints;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public Date getSignupTime()
    {
        return signupTime;
    }

    public void setSignupTime(Date signupTime)
    {
        this.signupTime = signupTime;
    }

    public String getSignCode()
    {
        return signCode;
    }

    public void setSignCode(String signCode)
    {
        this.signCode = signCode;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("signupId", getSignupId())
            .append("activityId", getActivityId())
            .append("userId", getUserId())
            .append("userName", getUserName())
            .append("activityTitle", getActivityTitle())
            .append("activityLocation", getActivityLocation())
            .append("activityStartTime", getActivityStartTime())
            .append("activityEndTime", getActivityEndTime())
            .append("activityPoints", getActivityPoints())
            .append("status", getStatus())
            .append("signupTime", getSignupTime())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("remark", getRemark())
            .toString();
    }
}
