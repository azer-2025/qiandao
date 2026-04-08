package com.bishe.organizer.domain;

import java.math.BigDecimal;
import com.bishe.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 收纳服务-服务项目
 */
public class OrganizerServiceItem extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 服务ID */
    private Long serviceId;

    /** 分类ID */
    private Long categoryId;

    /** 分类名称 */
    private String categoryName;

    /** 服务名称 */
    private String serviceName;

    /** 封面图 */
    private String serviceCover;

    /** 服务说明 */
    private String serviceDesc;

    /** 基础价格 */
    private BigDecimal price;

    /** 计价单位 */
    private String unit;

    /** 预计时长(分钟) */
    private Integer duration;

    /** 状态（0上架 1下架） */
    private String status;

    /** 排序 */
    private Integer orderNum;

    /** 成交次数 */
    private Integer salesCount;

    /** 评分 */
    private BigDecimal rating;

    public Long getServiceId()
    {
        return serviceId;
    }

    public void setServiceId(Long serviceId)
    {
        this.serviceId = serviceId;
    }

    public Long getCategoryId()
    {
        return categoryId;
    }

    public void setCategoryId(Long categoryId)
    {
        this.categoryId = categoryId;
    }

    public String getCategoryName()
    {
        return categoryName;
    }

    public void setCategoryName(String categoryName)
    {
        this.categoryName = categoryName;
    }

    public String getServiceName()
    {
        return serviceName;
    }

    public void setServiceName(String serviceName)
    {
        this.serviceName = serviceName;
    }

    public String getServiceCover()
    {
        return serviceCover;
    }

    public void setServiceCover(String serviceCover)
    {
        this.serviceCover = serviceCover;
    }

    public String getServiceDesc()
    {
        return serviceDesc;
    }

    public void setServiceDesc(String serviceDesc)
    {
        this.serviceDesc = serviceDesc;
    }

    public BigDecimal getPrice()
    {
        return price;
    }

    public void setPrice(BigDecimal price)
    {
        this.price = price;
    }

    public String getUnit()
    {
        return unit;
    }

    public void setUnit(String unit)
    {
        this.unit = unit;
    }

    public Integer getDuration()
    {
        return duration;
    }

    public void setDuration(Integer duration)
    {
        this.duration = duration;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public Integer getOrderNum()
    {
        return orderNum;
    }

    public void setOrderNum(Integer orderNum)
    {
        this.orderNum = orderNum;
    }

    public Integer getSalesCount()
    {
        return salesCount;
    }

    public void setSalesCount(Integer salesCount)
    {
        this.salesCount = salesCount;
    }

    public BigDecimal getRating()
    {
        return rating;
    }

    public void setRating(BigDecimal rating)
    {
        this.rating = rating;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("serviceId", getServiceId())
            .append("categoryId", getCategoryId())
            .append("categoryName", getCategoryName())
            .append("serviceName", getServiceName())
            .append("serviceCover", getServiceCover())
            .append("serviceDesc", getServiceDesc())
            .append("price", getPrice())
            .append("unit", getUnit())
            .append("duration", getDuration())
            .append("status", getStatus())
            .append("orderNum", getOrderNum())
            .append("salesCount", getSalesCount())
            .append("rating", getRating())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
