package com.bishe.organizer.service.impl;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bishe.common.utils.StringUtils;
import com.bishe.organizer.domain.OrganizerServiceItem;
import com.bishe.organizer.mapper.OrganizerServiceItemMapper;
import com.bishe.organizer.service.IOrganizerServiceItemService;

/**
 * 收纳服务-服务项目 服务层实现
 */
@Service
public class OrganizerServiceItemServiceImpl implements IOrganizerServiceItemService
{
    @Autowired
    private OrganizerServiceItemMapper itemMapper;

    @Override
    public OrganizerServiceItem selectOrganizerServiceItemById(Long serviceId)
    {
        return itemMapper.selectOrganizerServiceItemById(serviceId);
    }

    @Override
    public List<OrganizerServiceItem> selectOrganizerServiceItemList(OrganizerServiceItem item)
    {
        return itemMapper.selectOrganizerServiceItemList(item);
    }

    @Override
    public List<OrganizerServiceItem> selectOrganizerServiceItemListForApp(OrganizerServiceItem item)
    {
        return itemMapper.selectOrganizerServiceItemListForApp(item);
    }

    @Override
    public int insertOrganizerServiceItem(OrganizerServiceItem item)
    {
        if (StringUtils.isBlank(item.getStatus()))
        {
            item.setStatus("0");
        }
        if (item.getOrderNum() == null)
        {
            item.setOrderNum(0);
        }
        if (item.getSalesCount() == null)
        {
            item.setSalesCount(0);
        }
        if (item.getRating() == null)
        {
            item.setRating(new BigDecimal("5.00"));
        }
        return itemMapper.insertOrganizerServiceItem(item);
    }

    @Override
    public int updateOrganizerServiceItem(OrganizerServiceItem item)
    {
        return itemMapper.updateOrganizerServiceItem(item);
    }

    @Override
    public int deleteOrganizerServiceItemByIds(Long[] serviceIds)
    {
        return itemMapper.deleteOrganizerServiceItemByIds(serviceIds);
    }

    @Override
    public int deleteOrganizerServiceItemById(Long serviceId)
    {
        return itemMapper.deleteOrganizerServiceItemById(serviceId);
    }
}
