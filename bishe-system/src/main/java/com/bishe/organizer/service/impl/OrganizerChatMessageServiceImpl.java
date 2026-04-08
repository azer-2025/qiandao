package com.bishe.organizer.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bishe.common.utils.StringUtils;
import com.bishe.organizer.domain.OrganizerChatMessage;
import com.bishe.organizer.mapper.OrganizerChatMessageMapper;
import com.bishe.organizer.service.IOrganizerChatMessageService;

/**
 * 收纳服务-在线咨询消息 服务层实现
 */
@Service
public class OrganizerChatMessageServiceImpl implements IOrganizerChatMessageService
{
    @Autowired
    private OrganizerChatMessageMapper messageMapper;

    @Override
    public OrganizerChatMessage selectOrganizerChatMessageById(Long messageId)
    {
        return messageMapper.selectOrganizerChatMessageById(messageId);
    }

    @Override
    public List<OrganizerChatMessage> selectOrganizerChatMessageList(OrganizerChatMessage message)
    {
        return messageMapper.selectOrganizerChatMessageList(message);
    }

    @Override
    public int insertOrganizerChatMessage(OrganizerChatMessage message)
    {
        if (message.getSendTime() == null)
        {
            message.setSendTime(new Date());
        }
        if (StringUtils.isBlank(message.getReadFlag()))
        {
            message.setReadFlag("N");
        }
        return messageMapper.insertOrganizerChatMessage(message);
    }

    @Override
    public int deleteOrganizerChatMessageById(Long messageId)
    {
        return messageMapper.deleteOrganizerChatMessageById(messageId);
    }
}
