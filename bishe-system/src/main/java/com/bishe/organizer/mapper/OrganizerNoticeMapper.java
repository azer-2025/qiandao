package com.bishe.organizer.mapper;

import java.util.List;
import com.bishe.organizer.domain.OrganizerNotice;

/**
 * 收纳服务-平台公告 Mapper接口
 */
public interface OrganizerNoticeMapper
{
    OrganizerNotice selectOrganizerNoticeById(Long noticeId);

    List<OrganizerNotice> selectOrganizerNoticeList(OrganizerNotice notice);

    int insertOrganizerNotice(OrganizerNotice notice);

    int updateOrganizerNotice(OrganizerNotice notice);

    int deleteOrganizerNoticeById(Long noticeId);

    int deleteOrganizerNoticeByIds(Long[] noticeIds);
}
