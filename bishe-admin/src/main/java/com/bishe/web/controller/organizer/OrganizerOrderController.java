package com.bishe.web.controller.organizer;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.bishe.common.core.controller.BaseController;
import com.bishe.common.core.domain.AjaxResult;
import com.bishe.common.core.page.TableDataInfo;
import com.bishe.common.utils.SecurityUtils;
import com.bishe.organizer.domain.OrganizerOrder;
import com.bishe.organizer.service.IOrganizerOrderService;

/**
 * 订单管理
 */
@RestController
@RequestMapping("/organizer/order")
public class OrganizerOrderController extends BaseController
{
    @Autowired
    private IOrganizerOrderService orderService;

    @PreAuthorize("@ss.hasPermi('organizer:order:list')")
    @GetMapping("/list")
    public TableDataInfo list(OrganizerOrder order)
    {
        startPage();
        List<OrganizerOrder> list = orderService.selectOrganizerOrderList(order);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('organizer:order:query')")
    @GetMapping(value = "/{orderId}")
    public AjaxResult getInfo(@PathVariable Long orderId)
    {
        return success(orderService.selectOrganizerOrderById(orderId));
    }

    @PreAuthorize("@ss.hasPermi('organizer:order:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody OrganizerOrder order)
    {
        order.setUpdateBy(SecurityUtils.getUsername());
        return toAjax(orderService.updateOrganizerOrder(order));
    }

    @PreAuthorize("@ss.hasPermi('organizer:order:dispatch')")
    @PutMapping("/dispatch")
    public AjaxResult dispatch(@RequestBody OrganizerOrder order)
    {
        order.setOrderStatus("1");
        order.setUpdateBy(SecurityUtils.getUsername());
        return toAjax(orderService.updateOrganizerOrder(order));
    }

    @PreAuthorize("@ss.hasPermi('organizer:order:remove')")
    @DeleteMapping("/{orderIds}")
    public AjaxResult remove(@PathVariable Long[] orderIds)
    {
        return toAjax(orderService.deleteOrganizerOrderByIds(orderIds));
    }
}
