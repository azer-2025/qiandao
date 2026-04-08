package com.bishe.study.domain.vo;

import java.math.BigDecimal;

/**
 * 个人中心信息
 */
public class StudyProfileVo
{
    private Long userId;

    private String userName;

    private String nickName;

    private String avatar;

    private String phonenumber;

    private String email;

    private Long signupCount;

    private Long signinCount;

    private Long warningCount;

    private BigDecimal totalPoints;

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

    public String getNickName()
    {
        return nickName;
    }

    public void setNickName(String nickName)
    {
        this.nickName = nickName;
    }

    public String getAvatar()
    {
        return avatar;
    }

    public void setAvatar(String avatar)
    {
        this.avatar = avatar;
    }

    public String getPhonenumber()
    {
        return phonenumber;
    }

    public void setPhonenumber(String phonenumber)
    {
        this.phonenumber = phonenumber;
    }

    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public Long getSignupCount()
    {
        return signupCount;
    }

    public void setSignupCount(Long signupCount)
    {
        this.signupCount = signupCount;
    }

    public Long getSigninCount()
    {
        return signinCount;
    }

    public void setSigninCount(Long signinCount)
    {
        this.signinCount = signinCount;
    }

    public Long getWarningCount()
    {
        return warningCount;
    }

    public void setWarningCount(Long warningCount)
    {
        this.warningCount = warningCount;
    }

    public BigDecimal getTotalPoints()
    {
        return totalPoints;
    }

    public void setTotalPoints(BigDecimal totalPoints)
    {
        this.totalPoints = totalPoints;
    }
}
