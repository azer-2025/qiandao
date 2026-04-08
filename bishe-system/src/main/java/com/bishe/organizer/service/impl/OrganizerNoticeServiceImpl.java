package com.bishe.organizer.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bishe.common.utils.StringUtils;
import com.bishe.organizer.domain.OrganizerNotice;
import com.bishe.organizer.mapper.OrganizerNoticeMapper;
import com.bishe.organizer.service.IOrganizerNoticeService;

/**
 * 收纳服务-平台公告 服务层实现
 */
@Service
public class OrganizerNoticeServiceImpl implements IOrganizerNoticeService
{
    @Autowired
    private OrganizerNoticeMapper noticeMapper;

    @Override
    public OrganizerNotice selectOrganizerNoticeById(Long noticeId)
    {
        return noticeMapper.selectOrganizerNoticeById(noticeId);
    }

    @Override
    public List<OrganizerNotice> selectOrganizerNoticeList(OrganizerNotice notice)
    {
        return noticeMapper.selectOrganizerNoticeList(notice);
    }

    @Override
    public int insertOrganizerNotice(OrganizerNotice notice)
    {
        if (StringUtils.isBlank(notice.getStatus()))
        {
            notice.setStatus("0");
        }
        return noticeMapper.insertOrganizerNotice(notice);
    }

    @Override
    public int updateOrganizerNotice(OrganizerNotice notice)
    {
        return noticeMapper.updateOrganizerNotice(notice);
    }

    @Override
    public int deleteOrganizerNoticeByIds(Long[] noticeIds)
    {
        return noticeMapper.deleteOrganizerNoticeByIds(noticeIds);
    }

    @Override
    public int deleteOrganizerNoticeById(Long noticeId)
    {
        return noticeMapper.deleteOrganizerNoticeById(noticeId);
    }
}
