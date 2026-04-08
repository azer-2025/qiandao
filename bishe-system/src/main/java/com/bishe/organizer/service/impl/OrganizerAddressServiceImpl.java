package com.bishe.organizer.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bishe.organizer.domain.OrganizerAddress;
import com.bishe.organizer.mapper.OrganizerAddressMapper;
import com.bishe.organizer.service.IOrganizerAddressService;

/**
 * 收纳服务-用户地址 服务层实现
 */
@Service
public class OrganizerAddressServiceImpl implements IOrganizerAddressService
{
    @Autowired
    private OrganizerAddressMapper addressMapper;

    @Override
    public OrganizerAddress selectOrganizerAddressById(Long addressId)
    {
        return addressMapper.selectOrganizerAddressById(addressId);
    }

    @Override
    public List<OrganizerAddress> selectOrganizerAddressList(OrganizerAddress address)
    {
        return addressMapper.selectOrganizerAddressList(address);
    }

    @Override
    public int insertOrganizerAddress(OrganizerAddress address)
    {
        return addressMapper.insertOrganizerAddress(address);
    }

    @Override
    public int updateOrganizerAddress(OrganizerAddress address)
    {
        return addressMapper.updateOrganizerAddress(address);
    }

    @Override
    public int deleteOrganizerAddressByIds(Long[] addressIds)
    {
        return addressMapper.deleteOrganizerAddressByIds(addressIds);
    }

    @Override
    public int deleteOrganizerAddressById(Long addressId)
    {
        return addressMapper.deleteOrganizerAddressById(addressId);
    }
}
