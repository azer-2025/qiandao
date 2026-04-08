package com.bishe.organizer.service;

import java.util.List;
import com.bishe.organizer.domain.OrganizerChatMessage;

/**
 * 收纳服务-在线咨询消息 服务层
 */
public interface IOrganizerChatMessageService
{
    OrganizerChatMessage selectOrganizerChatMessageById(Long messageId);

    List<OrganizerChatMessage> selectOrganizerChatMessageList(OrganizerChatMessage message);

    int insertOrganizerChatMessage(OrganizerChatMessage message);

    int deleteOrganizerChatMessageById(Long messageId);
}
