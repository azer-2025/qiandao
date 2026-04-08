package com.bishe.organizer.service;

import java.util.List;
import com.bishe.organizer.domain.OrganizerServiceItem;

/**
 * 收纳服务-服务项目 服务层
 */
public interface IOrganizerServiceItemService
{
    OrganizerServiceItem selectOrganizerServiceItemById(Long serviceId);

    List<OrganizerServiceItem> selectOrganizerServiceItemList(OrganizerServiceItem item);

    List<OrganizerServiceItem> selectOrganizerServiceItemListForApp(OrganizerServiceItem item);

    int insertOrganizerServiceItem(OrganizerServiceItem item);

    int updateOrganizerServiceItem(OrganizerServiceItem item);

    int deleteOrganizerServiceItemByIds(Long[] serviceIds);

    int deleteOrganizerServiceItemById(Long serviceId);
}
