package com.bishe.organizer.mapper;

import java.util.List;
import com.bishe.organizer.domain.OrganizerOrder;

/**
 * 收纳服务-订单 Mapper接口
 */
public interface OrganizerOrderMapper
{
    OrganizerOrder selectOrganizerOrderById(Long orderId);

    OrganizerOrder selectOrganizerOrderByOrderNo(String orderNo);

    List<OrganizerOrder> selectOrganizerOrderList(OrganizerOrder order);

    List<OrganizerOrder> selectOrganizerOrderListForApp(OrganizerOrder order);

    List<OrganizerOrder> selectOrganizerOpenOrderList();

    int insertOrganizerOrder(OrganizerOrder order);

    int updateOrganizerOrder(OrganizerOrder order);

    int updateOrganizerOrderStatus(OrganizerOrder order);

    int deleteOrganizerOrderById(Long orderId);

    int deleteOrganizerOrderByIds(Long[] orderIds);
}
