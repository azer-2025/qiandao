package com.bishe.study.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.bishe.common.core.domain.BaseEntity;

/**
 * 校园活动-签到积分记录
 */
public class StudyActivitySignin extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 签到ID */
    private Long signinId;

    /** 活动ID */
    private Long activityId;

    /** 用户ID */
    private Long userId;

    /** 用户账号 */
    private String userName;

    /** 活动标题 */
    private String activityTitle;

    /** 签到时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date signinTime;

    /** 签到纬度 */
    private BigDecimal signLatitude;

    /** 签到经度 */
    private BigDecimal signLongitude;

    /** 状态（0正常 1迟到 2无效） */
    private String status;

    /** 获得积分 */
    private BigDecimal pointValue;

    /** 是否调整（0否 1是） */
    private String adjustFlag;

    public Long getSigninId()
    {
        return signinId;
    }

    public void setSigninId(Long signinId)
    {
        this.signinId = signinId;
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

    public Date getSigninTime()
    {
        return signinTime;
    }

    public void setSigninTime(Date signinTime)
    {
        this.signinTime = signinTime;
    }

    public BigDecimal getSignLatitude()
    {
        return signLatitude;
    }

    public void setSignLatitude(BigDecimal signLatitude)
    {
        this.signLatitude = signLatitude;
    }

    public BigDecimal getSignLongitude()
    {
        return signLongitude;
    }

    public void setSignLongitude(BigDecimal signLongitude)
    {
        this.signLongitude = signLongitude;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public BigDecimal getPointValue()
    {
        return pointValue;
    }

    public void setPointValue(BigDecimal pointValue)
    {
        this.pointValue = pointValue;
    }

    public String getAdjustFlag()
    {
        return adjustFlag;
    }

    public void setAdjustFlag(String adjustFlag)
    {
        this.adjustFlag = adjustFlag;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("signinId", getSigninId())
            .append("activityId", getActivityId())
            .append("userId", getUserId())
            .append("userName", getUserName())
            .append("activityTitle", getActivityTitle())
            .append("signinTime", getSigninTime())
            .append("signLatitude", getSignLatitude())
            .append("signLongitude", getSignLongitude())
            .append("status", getStatus())
            .append("pointValue", getPointValue())
            .append("adjustFlag", getAdjustFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
