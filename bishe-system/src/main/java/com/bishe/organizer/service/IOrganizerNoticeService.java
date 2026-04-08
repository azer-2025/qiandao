package com.bishe.organizer.service;

import java.util.List;
import com.bishe.organizer.domain.OrganizerNotice;

/**
 * 收纳服务-平台公告 服务层
 */
public interface IOrganizerNoticeService
{
    OrganizerNotice selectOrganizerNoticeById(Long noticeId);

    List<OrganizerNotice> selectOrganizerNoticeList(OrganizerNotice notice);

    int insertOrganizerNotice(OrganizerNotice notice);

    int updateOrganizerNotice(OrganizerNotice notice);

    int deleteOrganizerNoticeByIds(Long[] noticeIds);

    int deleteOrganizerNoticeById(Long noticeId);
}
