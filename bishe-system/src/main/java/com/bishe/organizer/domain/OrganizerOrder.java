package com.bishe.organizer.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.bishe.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 收纳服务-订单
 */
public class OrganizerOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 订单ID */
    private Long orderId;

    /** 订单编号 */
    private String orderNo;

    /** 用户ID */
    private Long userId;

    /** 用户账号 */
    private String userName;

    /** 收纳师ID */
    private Long workerId;

    /** 收纳师姓名 */
    private String workerName;

    /** 服务ID */
    private Long serviceId;

    /** 服务名称 */
    private String serviceName;

    /** 服务单价 */
    private BigDecimal servicePrice;

    /** 服务金额 */
    private BigDecimal serviceAmount;

    /** 优惠金额 */
    private BigDecimal discountAmount;

    /** 用户优惠券ID */
    private Long userCouponId;

    /** 实付金额 */
    private BigDecimal payAmount;

    /** 支付状态（0待支付 1已支付 2已退款） */
    private String payStatus;

    /** 订单状态（0待接单 1待服务 2已完成 3已取消） */
    private String orderStatus;

    /** 地址ID */
    private Long addressId;

    /** 联系人 */
    private String contactName;

    /** 联系电话 */
    private String contactPhone;

    /** 预约时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date serviceTime;

    /** 服务地址 */
    private String serviceAddress;

    /** 用户备注 */
    private String remark;

    /** 取消原因 */
    private String cancelReason;

    /** 评价分数 */
    private Integer evaluateScore;

    /** 评价内容 */
    private String evaluateContent;

    /** 评价时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date evaluateTime;

    /** 后台备注 */
    private String remarkAdmin;

    public Long getOrderId()
    {
        return orderId;
    }

    public void setOrderId(Long orderId)
    {
        this.orderId = orderId;
    }

    public String getOrderNo()
    {
        return orderNo;
    }

    public void setOrderNo(String orderNo)
    {
        this.orderNo = orderNo;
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

    public Long getWorkerId()
    {
        return workerId;
    }

    public void setWorkerId(Long workerId)
    {
        this.workerId = workerId;
    }

    public String getWorkerName()
    {
        return workerName;
    }

    public void setWorkerName(String workerName)
    {
        this.workerName = workerName;
    }

    public Long getServiceId()
    {
        return serviceId;
    }

    public void setServiceId(Long serviceId)
    {
        this.serviceId = serviceId;
    }

    public String getServiceName()
    {
        return serviceName;
    }

    public void setServiceName(String serviceName)
    {
        this.serviceName = serviceName;
    }

    public BigDecimal getServicePrice()
    {
        return servicePrice;
    }

    public void setServicePrice(BigDecimal servicePrice)
    {
        this.servicePrice = servicePrice;
    }

    public BigDecimal getServiceAmount()
    {
        return serviceAmount;
    }

    public void setServiceAmount(BigDecimal serviceAmount)
    {
        this.serviceAmount = serviceAmount;
    }

    public BigDecimal getDiscountAmount()
    {
        return discountAmount;
    }

    public void setDiscountAmount(BigDecimal discountAmount)
    {
        this.discountAmount = discountAmount;
    }

    public Long getUserCouponId()
    {
        return userCouponId;
    }

    public void setUserCouponId(Long userCouponId)
    {
        this.userCouponId = userCouponId;
    }

    public BigDecimal getPayAmount()
    {
        return payAmount;
    }

    public void setPayAmount(BigDecimal payAmount)
    {
        this.payAmount = payAmount;
    }

    public String getPayStatus()
    {
        return payStatus;
    }

    public void setPayStatus(String payStatus)
    {
        this.payStatus = payStatus;
    }

    public String getOrderStatus()
    {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus)
    {
        this.orderStatus = orderStatus;
    }

    public Long getAddressId()
    {
        return addressId;
    }

    public void setAddressId(Long addressId)
    {
        this.addressId = addressId;
    }

    public String getContactName()
    {
        return contactName;
    }

    public void setContactName(String contactName)
    {
        this.contactName = contactName;
    }

    public String getContactPhone()
    {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone)
    {
        this.contactPhone = contactPhone;
    }

    public Date getServiceTime()
    {
        return serviceTime;
    }

    public void setServiceTime(Date serviceTime)
    {
        this.serviceTime = serviceTime;
    }

    public String getServiceAddress()
    {
        return serviceAddress;
    }

    public void setServiceAddress(String serviceAddress)
    {
        this.serviceAddress = serviceAddress;
    }

    public String getRemark()
    {
        return remark;
    }

    public void setRemark(String remark)
    {
        this.remark = remark;
    }

    public String getCancelReason()
    {
        return cancelReason;
    }

    public void setCancelReason(String cancelReason)
    {
        this.cancelReason = cancelReason;
    }

    public Integer getEvaluateScore()
    {
        return evaluateScore;
    }

    public void setEvaluateScore(Integer evaluateScore)
    {
        this.evaluateScore = evaluateScore;
    }

    public String getEvaluateContent()
    {
        return evaluateContent;
    }

    public void setEvaluateContent(String evaluateContent)
    {
        this.evaluateContent = evaluateContent;
    }

    public Date getEvaluateTime()
    {
        return evaluateTime;
    }

    public void setEvaluateTime(Date evaluateTime)
    {
        this.evaluateTime = evaluateTime;
    }

    public String getRemarkAdmin()
    {
        return remarkAdmin;
    }

    public void setRemarkAdmin(String remarkAdmin)
    {
        this.remarkAdmin = remarkAdmin;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("orderId", getOrderId())
            .append("orderNo", getOrderNo())
            .append("userId", getUserId())
            .append("userName", getUserName())
            .append("workerId", getWorkerId())
            .append("workerName", getWorkerName())
            .append("serviceId", getServiceId())
            .append("serviceName", getServiceName())
            .append("servicePrice", getServicePrice())
            .append("serviceAmount", getServiceAmount())
            .append("discountAmount", getDiscountAmount())
            .append("userCouponId", getUserCouponId())
            .append("payAmount", getPayAmount())
            .append("payStatus", getPayStatus())
            .append("orderStatus", getOrderStatus())
            .append("addressId", getAddressId())
            .append("contactName", getContactName())
            .append("contactPhone", getContactPhone())
            .append("serviceTime", getServiceTime())
            .append("serviceAddress", getServiceAddress())
            .append("remark", getRemark())
            .append("cancelReason", getCancelReason())
            .append("evaluateScore", getEvaluateScore())
            .append("evaluateContent", getEvaluateContent())
            .append("evaluateTime", getEvaluateTime())
            .append("remarkAdmin", getRemarkAdmin())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
