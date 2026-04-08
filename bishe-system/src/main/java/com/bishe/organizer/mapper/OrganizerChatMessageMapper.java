package com.bishe.organizer.mapper;

import java.util.List;
import com.bishe.organizer.domain.OrganizerChatMessage;

/**
 * 收纳服务-在线咨询消息 Mapper接口
 */
public interface OrganizerChatMessageMapper
{
    OrganizerChatMessage selectOrganizerChatMessageById(Long messageId);

    List<OrganizerChatMessage> selectOrganizerChatMessageList(OrganizerChatMessage message);

    int insertOrganizerChatMessage(OrganizerChatMessage message);

    int deleteOrganizerChatMessageById(Long messageId);
}
