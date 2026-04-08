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
import com.bishe.organizer.domain.OrganizerServiceCategory;
import com.bishe.organizer.service.IOrganizerServiceCategoryService;

/**
 * 收纳服务分类管理
 */
@RestController
@RequestMapping("/organizer/category")
public class OrganizerServiceCategoryController extends BaseController
{
    @Autowired
    private IOrganizerServiceCategoryService categoryService;

    @PreAuthorize("@ss.hasPermi('organizer:service:query')")
    @GetMapping("/list")
    public TableDataInfo list(OrganizerServiceCategory category)
    {
        startPage();
        List<OrganizerServiceCategory> list = categoryService.selectOrganizerServiceCategoryList(category);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('organizer:service:query')")
    @GetMapping(value = "/{categoryId}")
    public AjaxResult getInfo(@PathVariable Long categoryId)
    {
        return success(categoryService.selectOrganizerServiceCategoryById(categoryId));
    }

    @PreAuthorize("@ss.hasPermi('organizer:service:add')")
    @PostMapping
    public AjaxResult add(@RequestBody OrganizerServiceCategory category)
    {
        category.setCreateBy(SecurityUtils.getUsername());
        return toAjax(categoryService.insertOrganizerServiceCategory(category));
    }

    @PreAuthorize("@ss.hasPermi('organizer:service:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody OrganizerServiceCategory category)
    {
        category.setUpdateBy(SecurityUtils.getUsername());
        return toAjax(categoryService.updateOrganizerServiceCategory(category));
    }

    @PreAuthorize("@ss.hasPermi('organizer:service:remove')")
    @DeleteMapping("/{categoryIds}")
    public AjaxResult remove(@PathVariable Long[] categoryIds)
    {
        return toAjax(categoryService.deleteOrganizerServiceCategoryByIds(categoryIds));
    }
}
