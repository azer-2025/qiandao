package com.bishe.organizer.service;

import java.util.List;
import com.bishe.organizer.domain.OrganizerWithdraw;

/**
 * 收纳服务-提现记录 服务层
 */
public interface IOrganizerWithdrawService
{
    OrganizerWithdraw selectOrganizerWithdrawById(Long withdrawId);

    List<OrganizerWithdraw> selectOrganizerWithdrawList(OrganizerWithdraw withdraw);

    int insertOrganizerWithdraw(OrganizerWithdraw withdraw);

    int updateOrganizerWithdraw(OrganizerWithdraw withdraw);

    int deleteOrganizerWithdrawByIds(Long[] withdrawIds);

    int deleteOrganizerWithdrawById(Long withdrawId);
}
