package com.bishe.organizer.service.impl;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bishe.common.utils.StringUtils;
import com.bishe.organizer.domain.OrganizerOrder;
import com.bishe.organizer.mapper.OrganizerOrderMapper;
import com.bishe.organizer.service.IOrganizerOrderService;

/**
 * 收纳服务-订单 服务层实现
 */
@Service
public class OrganizerOrderServiceImpl implements IOrganizerOrderService
{
    @Autowired
    private OrganizerOrderMapper orderMapper;

    @Override
    public OrganizerOrder selectOrganizerOrderById(Long orderId)
    {
        return orderMapper.selectOrganizerOrderById(orderId);
    }

    @Override
    public OrganizerOrder selectOrganizerOrderByOrderNo(String orderNo)
    {
        return orderMapper.selectOrganizerOrderByOrderNo(orderNo);
    }

    @Override
    public List<OrganizerOrder> selectOrganizerOrderList(OrganizerOrder order)
    {
        return orderMapper.selectOrganizerOrderList(order);
    }

    @Override
    public List<OrganizerOrder> selectOrganizerOrderListForApp(OrganizerOrder order)
    {
        return orderMapper.selectOrganizerOrderListForApp(order);
    }

    @Override
    public List<OrganizerOrder> selectOrganizerOpenOrderList()
    {
        return orderMapper.selectOrganizerOpenOrderList();
    }

    @Override
    public int insertOrganizerOrder(OrganizerOrder order)
    {
        if (StringUtils.isBlank(order.getOrderNo()))
        {
            order.setOrderNo(buildOrderNo());
        }
        if (order.getServicePrice() == null)
        {
            order.setServicePrice(BigDecimal.ZERO);
        }
        if (order.getServiceAmount() == null)
        {
            order.setServiceAmount(order.getServicePrice());
        }
        if (order.getDiscountAmount() == null)
        {
            order.setDiscountAmount(BigDecimal.ZERO);
        }
        if (order.getPayAmount() == null)
        {
            order.setPayAmount(order.getServiceAmount().subtract(order.getDiscountAmount()));
        }
        if (StringUtils.isBlank(order.getPayStatus()))
        {
            order.setPayStatus("0");
        }
        if (StringUtils.isBlank(order.getOrderStatus()))
        {
            order.setOrderStatus("0");
        }
        return orderMapper.insertOrganizerOrder(order);
    }

    @Override
    public int updateOrganizerOrder(OrganizerOrder order)
    {
        return orderMapper.updateOrganizerOrder(order);
    }

    @Override
    public int updateOrganizerOrderStatus(OrganizerOrder order)
    {
        return orderMapper.updateOrganizerOrderStatus(order);
    }

    @Override
    public int deleteOrganizerOrderByIds(Long[] orderIds)
    {
        return orderMapper.deleteOrganizerOrderByIds(orderIds);
    }

    @Override
    public int deleteOrganizerOrderById(Long orderId)
    {
        return orderMapper.deleteOrganizerOrderById(orderId);
    }

    private String buildOrderNo()
    {
        String time = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        int random = (int) ((Math.random() * 9 + 1) * 1000);
        return time + random;
    }
}
