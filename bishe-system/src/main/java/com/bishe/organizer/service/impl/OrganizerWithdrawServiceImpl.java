package com.bishe.organizer.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bishe.common.utils.StringUtils;
import com.bishe.organizer.domain.OrganizerWithdraw;
import com.bishe.organizer.mapper.OrganizerWithdrawMapper;
import com.bishe.organizer.service.IOrganizerWithdrawService;

/**
 * 收纳服务-提现记录 服务层实现
 */
@Service
public class OrganizerWithdrawServiceImpl implements IOrganizerWithdrawService
{
    @Autowired
    private OrganizerWithdrawMapper withdrawMapper;

    @Override
    public OrganizerWithdraw selectOrganizerWithdrawById(Long withdrawId)
    {
        return withdrawMapper.selectOrganizerWithdrawById(withdrawId);
    }

    @Override
    public List<OrganizerWithdraw> selectOrganizerWithdrawList(OrganizerWithdraw withdraw)
    {
        return withdrawMapper.selectOrganizerWithdrawList(withdraw);
    }

    @Override
    public int insertOrganizerWithdraw(OrganizerWithdraw withdraw)
    {
        if (StringUtils.isBlank(withdraw.getStatus()))
        {
            withdraw.setStatus("0");
        }
        if (withdraw.getCreateTime() == null)
        {
            withdraw.setCreateTime(new Date());
        }
        return withdrawMapper.insertOrganizerWithdraw(withdraw);
    }

    @Override
    public int updateOrganizerWithdraw(OrganizerWithdraw withdraw)
    {
        return withdrawMapper.updateOrganizerWithdraw(withdraw);
    }

    @Override
    public int deleteOrganizerWithdrawByIds(Long[] withdrawIds)
    {
        return withdrawMapper.deleteOrganizerWithdrawByIds(withdrawIds);
    }

    @Override
    public int deleteOrganizerWithdrawById(Long withdrawId)
    {
        return withdrawMapper.deleteOrganizerWithdrawById(withdrawId);
    }
}
