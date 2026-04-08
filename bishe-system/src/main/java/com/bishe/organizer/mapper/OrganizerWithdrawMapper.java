package com.bishe.organizer.mapper;

import java.util.List;
import com.bishe.organizer.domain.OrganizerWithdraw;

/**
 * 收纳服务-提现记录 Mapper接口
 */
public interface OrganizerWithdrawMapper
{
    OrganizerWithdraw selectOrganizerWithdrawById(Long withdrawId);

    List<OrganizerWithdraw> selectOrganizerWithdrawList(OrganizerWithdraw withdraw);

    int insertOrganizerWithdraw(OrganizerWithdraw withdraw);

    int updateOrganizerWithdraw(OrganizerWithdraw withdraw);

    int deleteOrganizerWithdrawById(Long withdrawId);

    int deleteOrganizerWithdrawByIds(Long[] withdrawIds);
}
