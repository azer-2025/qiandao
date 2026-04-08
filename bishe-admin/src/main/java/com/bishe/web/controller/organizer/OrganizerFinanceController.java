package com.bishe.web.controller.organizer;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.bishe.common.core.controller.BaseController;
import com.bishe.common.core.domain.AjaxResult;
import com.bishe.common.core.domain.entity.SysUser;
import com.bishe.common.core.page.TableDataInfo;
import com.bishe.common.utils.SecurityUtils;
import com.bishe.organizer.domain.OrganizerOrder;
import com.bishe.organizer.domain.OrganizerWorker;
import com.bishe.organizer.domain.OrganizerWithdraw;
import com.bishe.organizer.service.IOrganizerOrderService;
import com.bishe.organizer.service.IOrganizerWorkerService;
import com.bishe.organizer.service.IOrganizerWithdrawService;
import com.bishe.system.service.ISysUserService;

/**
 * 财务管理
 */
@RestController
@RequestMapping("/organizer/finance")
public class OrganizerFinanceController extends BaseController
{
    @Autowired
    private IOrganizerOrderService orderService;

    @Autowired
    private IOrganizerWorkerService workerService;

    @Autowired
    private ISysUserService userService;

    @Autowired
    private IOrganizerWithdrawService withdrawService;

    @PreAuthorize("@ss.hasPermi('organizer:finance:list')")
    @GetMapping("/overview")
    public AjaxResult overview()
    {
        List<OrganizerOrder> orders = orderService.selectOrganizerOrderList(new OrganizerOrder());
        BigDecimal totalIncome = BigDecimal.ZERO;
        long paidCount = 0;
        for (OrganizerOrder order : orders)
        {
            if ("1".equals(order.getPayStatus()))
            {
                paidCount++;
                if (order.getPayAmount() != null)
                {
                    totalIncome = totalIncome.add(order.getPayAmount());
                }
            }
        }

        List<SysUser> users = userService.selectUserList(new SysUser());
        long userCount = users.stream().filter(item -> item.getUserId() != null && item.getUserId() > 2).count();
        long workerCount = workerService.selectOrganizerWorkerList(new OrganizerWorker()).size();

        Map<String, Object> trend = buildTrend(orders);
        Map<String, Object> data = new HashMap<>();
        data.put("orderCount", orders.size());
        data.put("paidCount", paidCount);
        data.put("totalIncome", totalIncome);
        data.put("userCount", userCount);
        data.put("workerCount", workerCount);
        data.putAll(trend);
        return success(data);
    }

    @PreAuthorize("@ss.hasPermi('organizer:finance:query')")
    @GetMapping("/withdraw/list")
    public TableDataInfo withdrawList(OrganizerWithdraw withdraw)
    {
        startPage();
        List<OrganizerWithdraw> list = withdrawService.selectOrganizerWithdrawList(withdraw);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('organizer:finance:audit')")
    @PutMapping("/withdraw/audit")
    public AjaxResult auditWithdraw(@RequestBody OrganizerWithdraw withdraw)
    {
        withdraw.setAuditBy(SecurityUtils.getUsername());
        withdraw.setAuditTime(new java.util.Date());
        return toAjax(withdrawService.updateOrganizerWithdraw(withdraw));
    }

    private Map<String, Object> buildTrend(List<OrganizerOrder> orders)
    {
        Map<LocalDate, Integer> orderMap = new HashMap<>();
        Map<LocalDate, BigDecimal> incomeMap = new HashMap<>();
        for (OrganizerOrder order : orders)
        {
            if (order.getCreateTime() == null)
            {
                continue;
            }
            LocalDate date = order.getCreateTime().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            orderMap.put(date, orderMap.getOrDefault(date, 0) + 1);
            if ("1".equals(order.getPayStatus()))
            {
                BigDecimal income = incomeMap.getOrDefault(date, BigDecimal.ZERO);
                incomeMap.put(date, income.add(order.getPayAmount() == null ? BigDecimal.ZERO : order.getPayAmount()));
            }
        }

        List<String> dates = new ArrayList<>();
        List<Integer> counts = new ArrayList<>();
        List<BigDecimal> incomes = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd");
        for (int i = 6; i >= 0; i--)
        {
            LocalDate date = LocalDate.now().minusDays(i);
            dates.add(date.format(formatter));
            counts.add(orderMap.getOrDefault(date, 0));
            incomes.add(incomeMap.getOrDefault(date, BigDecimal.ZERO));
        }
        Map<String, Object> trend = new HashMap<>();
        trend.put("trendDates", dates);
        trend.put("trendOrders", counts);
        trend.put("trendIncome", incomes);
        return trend;
    }
}
