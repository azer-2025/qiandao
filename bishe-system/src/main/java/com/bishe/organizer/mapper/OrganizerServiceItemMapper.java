package com.bishe.organizer.mapper;

import java.util.List;
import com.bishe.organizer.domain.OrganizerServiceItem;

/**
 * 收纳服务-服务项目 Mapper接口
 */
public interface OrganizerServiceItemMapper
{
    OrganizerServiceItem selectOrganizerServiceItemById(Long serviceId);

    List<OrganizerServiceItem> selectOrganizerServiceItemList(OrganizerServiceItem item);

    List<OrganizerServiceItem> selectOrganizerServiceItemListForApp(OrganizerServiceItem item);

    int insertOrganizerServiceItem(OrganizerServiceItem item);

    int updateOrganizerServiceItem(OrganizerServiceItem item);

    int deleteOrganizerServiceItemById(Long serviceId);

    int deleteOrganizerServiceItemByIds(Long[] serviceIds);
}
