package com.bishe.organizer.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.bishe.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 收纳服务-用户优惠券
 */
public class OrganizerUserCoupon extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 用户优惠券ID */
    private Long userCouponId;

    /** 优惠券ID */
    private Long couponId;

    /** 用户ID */
    private Long userId;

    /** 优惠券名称 */
    private String couponName;

    /** 状态（0未使用 1已使用 2已过期） */
    private String status;

    /** 领取时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date receiveTime;

    /** 使用时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date useTime;

    /** 关联订单ID */
    private Long orderId;

    public Long getUserCouponId()
    {
        return userCouponId;
    }

    public void setUserCouponId(Long userCouponId)
    {
        this.userCouponId = userCouponId;
    }

    public Long getCouponId()
    {
        return couponId;
    }

    public void setCouponId(Long couponId)
    {
        this.couponId = couponId;
    }

    public Long getUserId()
    {
        return userId;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public String getCouponName()
    {
        return couponName;
    }

    public void setCouponName(String couponName)
    {
        this.couponName = couponName;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public Date getReceiveTime()
    {
        return receiveTime;
    }

    public void setReceiveTime(Date receiveTime)
    {
        this.receiveTime = receiveTime;
    }

    public Date getUseTime()
    {
        return useTime;
    }

    public void setUseTime(Date useTime)
    {
        this.useTime = useTime;
    }

    public Long getOrderId()
    {
        return orderId;
    }

    public void setOrderId(Long orderId)
    {
        this.orderId = orderId;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("userCouponId", getUserCouponId())
            .append("couponId", getCouponId())
            .append("userId", getUserId())
            .append("couponName", getCouponName())
            .append("status", getStatus())
            .append("receiveTime", getReceiveTime())
            .append("useTime", getUseTime())
            .append("orderId", getOrderId())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("remark", getRemark())
            .toString();
    }
}
