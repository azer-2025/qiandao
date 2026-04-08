package com.bishe.organizer.service;

import java.util.List;
import com.bishe.organizer.domain.OrganizerAddress;

/**
 * 收纳服务-用户地址 服务层
 */
public interface IOrganizerAddressService
{
    OrganizerAddress selectOrganizerAddressById(Long addressId);

    List<OrganizerAddress> selectOrganizerAddressList(OrganizerAddress address);

    int insertOrganizerAddress(OrganizerAddress address);

    int updateOrganizerAddress(OrganizerAddress address);

    int deleteOrganizerAddressByIds(Long[] addressIds);

    int deleteOrganizerAddressById(Long addressId);
}
