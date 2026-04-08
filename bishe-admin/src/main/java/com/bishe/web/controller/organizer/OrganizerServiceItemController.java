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
import com.bishe.organizer.domain.OrganizerServiceItem;
import com.bishe.organizer.service.IOrganizerServiceItemService;

/**
 * 服务项目管理
 */
@RestController
@RequestMapping("/organizer/service")
public class OrganizerServiceItemController extends BaseController
{
    @Autowired
    private IOrganizerServiceItemService serviceItemService;

    @PreAuthorize("@ss.hasPermi('organizer:service:list')")
    @GetMapping("/list")
    public TableDataInfo list(OrganizerServiceItem item)
    {
        startPage();
        List<OrganizerServiceItem> list = serviceItemService.selectOrganizerServiceItemList(item);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('organizer:service:query')")
    @GetMapping(value = "/{serviceId}")
    public AjaxResult getInfo(@PathVariable Long serviceId)
    {
        return success(serviceItemService.selectOrganizerServiceItemById(serviceId));
    }

    @PreAuthorize("@ss.hasPermi('organizer:service:add')")
    @PostMapping
    public AjaxResult add(@RequestBody OrganizerServiceItem item)
    {
        item.setCreateBy(SecurityUtils.getUsername());
        return toAjax(serviceItemService.insertOrganizerServiceItem(item));
    }

    @PreAuthorize("@ss.hasPermi('organizer:service:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody OrganizerServiceItem item)
    {
        item.setUpdateBy(SecurityUtils.getUsername());
        return toAjax(serviceItemService.updateOrganizerServiceItem(item));
    }

    @PreAuthorize("@ss.hasPermi('organizer:service:remove')")
    @DeleteMapping("/{serviceIds}")
    public AjaxResult remove(@PathVariable Long[] serviceIds)
    {
        return toAjax(serviceItemService.deleteOrganizerServiceItemByIds(serviceIds));
    }
}
