package com.bishe.study.domain.vo;

import java.math.BigDecimal;

/**
 * 签到请求
 */
public class StudySigninRequest
{
    private String signCode;

    private String dynamicTicket;

    private BigDecimal latitude;

    private BigDecimal longitude;

    public String getSignCode()
    {
        return signCode;
    }

    public void setSignCode(String signCode)
    {
        this.signCode = signCode;
    }

    public String getDynamicTicket()
    {
        return dynamicTicket;
    }

    public void setDynamicTicket(String dynamicTicket)
    {
        this.dynamicTicket = dynamicTicket;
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
}
