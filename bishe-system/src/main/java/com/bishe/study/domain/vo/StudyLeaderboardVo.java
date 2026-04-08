package com.bishe.study.domain.vo;

import java.math.BigDecimal;

/**
 * 积分排行榜视图
 */
public class StudyLeaderboardVo
{
    private Long userId;

    private String userName;

    private String nickName;

    private BigDecimal totalPoints;

    private Long signCount;

    private String avatar;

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

    public BigDecimal getTotalPoints()
    {
        return totalPoints;
    }

    public void setTotalPoints(BigDecimal totalPoints)
    {
        this.totalPoints = totalPoints;
    }

    public Long getSignCount()
    {
        return signCount;
    }

    public void setSignCount(Long signCount)
    {
        this.signCount = signCount;
    }

    public String getAvatar()
    {
        return avatar;
    }

    public void setAvatar(String avatar)
    {
        this.avatar = avatar;
    }
}
