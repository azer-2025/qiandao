package com.bishe.organizer.mapper;

import java.util.List;
import com.bishe.organizer.domain.OrganizerAddress;

/**
 * 收纳服务-用户地址 Mapper接口
 */
public interface OrganizerAddressMapper
{
    OrganizerAddress selectOrganizerAddressById(Long addressId);

    List<OrganizerAddress> selectOrganizerAddressList(OrganizerAddress address);

    int insertOrganizerAddress(OrganizerAddress address);

    int updateOrganizerAddress(OrganizerAddress address);

    int deleteOrganizerAddressById(Long addressId);

    int deleteOrganizerAddressByIds(Long[] addressIds);
}
