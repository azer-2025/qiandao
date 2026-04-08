package com.bishe.organizer.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 收纳服务-在线咨询消息
 */
public class OrganizerChatMessage
{
    private static final long serialVersionUID = 1L;

    /** 消息ID */
    private Long messageId;

    /** 订单ID */
    private Long orderId;

    /** 用户ID */
    private Long userId;

    /** 收纳师ID */
    private Long workerId;

    /** 发送方（0用户 1收纳师 2客服） */
    private String senderType;

    /** 消息内容 */
    private String content;

    /** 发送时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date sendTime;

    /** 已读（Y是 N否） */
    private String readFlag;

    public Long getMessageId()
    {
        return messageId;
    }

    public void setMessageId(Long messageId)
    {
        this.messageId = messageId;
    }

    public Long getOrderId()
    {
        return orderId;
    }

    public void setOrderId(Long orderId)
    {
        this.orderId = orderId;
    }

    public Long getUserId()
    {
        return userId;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public Long getWorkerId()
    {
        return workerId;
    }

    public void setWorkerId(Long workerId)
    {
        this.workerId = workerId;
    }

    public String getSenderType()
    {
        return senderType;
    }

    public void setSenderType(String senderType)
    {
        this.senderType = senderType;
    }

    public String getContent()
    {
        return content;
    }

    public void setContent(String content)
    {
        this.content = content;
    }

    public Date getSendTime()
    {
        return sendTime;
    }

    public void setSendTime(Date sendTime)
    {
        this.sendTime = sendTime;
    }

    public String getReadFlag()
    {
        return readFlag;
    }

    public void setReadFlag(String readFlag)
    {
        this.readFlag = readFlag;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("messageId", getMessageId())
            .append("orderId", getOrderId())
            .append("userId", getUserId())
            .append("workerId", getWorkerId())
            .append("senderType", getSenderType())
            .append("content", getContent())
            .append("sendTime", getSendTime())
            .append("readFlag", getReadFlag())
            .toString();
    }
}
