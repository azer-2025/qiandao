package com.bishe.organizer.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.bishe.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 收纳服务-收纳师
 */
public class OrganizerWorker extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 收纳师ID */
    private Long workerId;

    /** 关联用户ID */
    private Long userId;

    /** 用户账号 */
    private String userName;

    /** 真实姓名 */
    private String realName;

    /** 联系电话 */
    private String phone;

    /** 性别（0男 1女 2未知） */
    private String sex;

    /** 身份证号 */
    private String idNumber;

    /** 头像 */
    private String avatar;

    /** 技能介绍 */
    private String skillDesc;

    /** 服务标签 */
    private String serviceTags;

    /** 服务区域 */
    private String serviceArea;

    /** 可服务时间 */
    private String serviceTime;

    /** 资质证书 */
    private String certificateUrls;

    /** 健康证明 */
    private String healthCertUrl;

    /** 状态（0待审核 1正常 2驳回 3停用） */
    private String status;

    /** 综合评分 */
    private BigDecimal rating;

    /** 接单数量 */
    private Integer orderCount;

    /** 完成数量 */
    private Integer completedCount;

    /** 取消数量 */
    private Integer cancelCount;

    /** 累计收益 */
    private BigDecimal totalIncome;

    /** 账户余额 */
    private BigDecimal balance;

    /** 审核人 */
    private String auditBy;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date auditTime;

    /** 审核备注 */
    private String auditRemark;

    public Long getWorkerId()
    {
        return workerId;
    }

    public void setWorkerId(Long workerId)
    {
        this.workerId = workerId;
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

    public String getRealName()
    {
        return realName;
    }

    public void setRealName(String realName)
    {
        this.realName = realName;
    }

    public String getPhone()
    {
        return phone;
    }

    public void setPhone(String phone)
    {
        this.phone = phone;
    }

    public String getSex()
    {
        return sex;
    }

    public void setSex(String sex)
    {
        this.sex = sex;
    }

    public String getIdNumber()
    {
        return idNumber;
    }

    public void setIdNumber(String idNumber)
    {
        this.idNumber = idNumber;
    }

    public String getAvatar()
    {
        return avatar;
    }

    public void setAvatar(String avatar)
    {
        this.avatar = avatar;
    }

    public String getSkillDesc()
    {
        return skillDesc;
    }

    public void setSkillDesc(String skillDesc)
    {
        this.skillDesc = skillDesc;
    }

    public String getServiceTags()
    {
        return serviceTags;
    }

    public void setServiceTags(String serviceTags)
    {
        this.serviceTags = serviceTags;
    }

    public String getServiceArea()
    {
        return serviceArea;
    }

    public void setServiceArea(String serviceArea)
    {
        this.serviceArea = serviceArea;
    }

    public String getServiceTime()
    {
        return serviceTime;
    }

    public void setServiceTime(String serviceTime)
    {
        this.serviceTime = serviceTime;
    }

    public String getCertificateUrls()
    {
        return certificateUrls;
    }

    public void setCertificateUrls(String certificateUrls)
    {
        this.certificateUrls = certificateUrls;
    }

    public String getHealthCertUrl()
    {
        return healthCertUrl;
    }

    public void setHealthCertUrl(String healthCertUrl)
    {
        this.healthCertUrl = healthCertUrl;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public BigDecimal getRating()
    {
        return rating;
    }

    public void setRating(BigDecimal rating)
    {
        this.rating = rating;
    }

    public Integer getOrderCount()
    {
        return orderCount;
    }

    public void setOrderCount(Integer orderCount)
    {
        this.orderCount = orderCount;
    }

    public Integer getCompletedCount()
    {
        return completedCount;
    }

    public void setCompletedCount(Integer completedCount)
    {
        this.completedCount = completedCount;
    }

    public Integer getCancelCount()
    {
        return cancelCount;
    }

    public void setCancelCount(Integer cancelCount)
    {
        this.cancelCount = cancelCount;
    }

    public BigDecimal getTotalIncome()
    {
        return totalIncome;
    }

    public void setTotalIncome(BigDecimal totalIncome)
    {
        this.totalIncome = totalIncome;
    }

    public BigDecimal getBalance()
    {
        return balance;
    }

    public void setBalance(BigDecimal balance)
    {
        this.balance = balance;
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
            .append("workerId", getWorkerId())
            .append("userId", getUserId())
            .append("userName", getUserName())
            .append("realName", getRealName())
            .append("phone", getPhone())
            .append("sex", getSex())
            .append("idNumber", getIdNumber())
            .append("avatar", getAvatar())
            .append("skillDesc", getSkillDesc())
            .append("serviceTags", getServiceTags())
            .append("serviceArea", getServiceArea())
            .append("serviceTime", getServiceTime())
            .append("certificateUrls", getCertificateUrls())
            .append("healthCertUrl", getHealthCertUrl())
            .append("status", getStatus())
            .append("rating", getRating())
            .append("orderCount", getOrderCount())
            .append("completedCount", getCompletedCount())
            .append("cancelCount", getCancelCount())
            .append("totalIncome", getTotalIncome())
            .append("balance", getBalance())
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
