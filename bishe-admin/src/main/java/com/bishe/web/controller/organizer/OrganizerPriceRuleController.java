package com.bishe.web.controller.organizer;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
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
import com.bishe.organizer.domain.OrganizerPriceRule;
import com.bishe.organizer.service.IOrganizerPriceRuleService;

/**
 * 价格体系管理
 */
@RestController
@RequestMapping("/organizer/price")
public class OrganizerPriceRuleController extends BaseController
{
    @Autowired
    private IOrganizerPriceRuleService priceRuleService;

    @PreAuthorize("@ss.hasPermi('organizer:price:list')")
    @GetMapping("/list")
    public TableDataInfo list(OrganizerPriceRule rule)
    {
        startPage();
        List<OrganizerPriceRule> list = priceRuleService.selectOrganizerPriceRuleList(rule);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('organizer:price:query')")
    @GetMapping(value = "/{ruleId}")
    public AjaxResult getInfo(@PathVariable Long ruleId)
    {
        return success(priceRuleService.selectOrganizerPriceRuleById(ruleId));
    }

    @PreAuthorize("@ss.hasPermi('organizer:price:add')")
    @PostMapping
    public AjaxResult add(@RequestBody OrganizerPriceRule rule)
    {
        rule.setCreateBy(SecurityUtils.getUsername());
        return toAjax(priceRuleService.insertOrganizerPriceRule(rule));
    }

    @PreAuthorize("@ss.hasPermi('organizer:price:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody OrganizerPriceRule rule)
    {
        rule.setUpdateBy(SecurityUtils.getUsername());
        return toAjax(priceRuleService.updateOrganizerPriceRule(rule));
    }

    @PreAuthorize("@ss.hasPermi('organizer:price:remove')")
    @DeleteMapping("/{ruleIds}")
    public AjaxResult remove(@PathVariable Long[] ruleIds)
    {
        return toAjax(priceRuleService.deleteOrganizerPriceRuleByIds(ruleIds));
    }
}
