package com.bishe.organizer.service;

import java.util.List;
import com.bishe.organizer.domain.OrganizerOrder;

/**
 * 收纳服务-订单 服务层
 */
public interface IOrganizerOrderService
{
    OrganizerOrder selectOrganizerOrderById(Long orderId);

    OrganizerOrder selectOrganizerOrderByOrderNo(String orderNo);

    List<OrganizerOrder> selectOrganizerOrderList(OrganizerOrder order);

    List<OrganizerOrder> selectOrganizerOrderListForApp(OrganizerOrder order);

    List<OrganizerOrder> selectOrganizerOpenOrderList();

    int insertOrganizerOrder(OrganizerOrder order);

    int updateOrganizerOrder(OrganizerOrder order);

    int updateOrganizerOrderStatus(OrganizerOrder order);

    int deleteOrganizerOrderByIds(Long[] orderIds);

    int deleteOrganizerOrderById(Long orderId);
}
