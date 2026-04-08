package com.bishe.web.controller.study;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.bishe.common.annotation.Log;
import com.bishe.common.core.controller.BaseController;
import com.bishe.common.core.domain.AjaxResult;
import com.bishe.common.core.page.TableDataInfo;
import com.bishe.common.enums.BusinessType;
import com.bishe.study.domain.StudyActivityCategory;
import com.bishe.study.service.IStudyActivityCategoryService;

/**
 * 活动分类管理
 */
@RestController
@RequestMapping("/study/category")
public class StudyActivityCategoryController extends BaseController
{
    @Autowired
    private IStudyActivityCategoryService studyActivityCategoryService;

    /**
     * 查询活动分类列表
     */
    @PreAuthorize("@ss.hasPermi('study:category:list')")
    @GetMapping("/list")
    public TableDataInfo list(StudyActivityCategory category)
    {
        startPage();
        List<StudyActivityCategory> list = studyActivityCategoryService.selectStudyActivityCategoryList(category);
        return getDataTable(list);
    }

    /**
     * 查询活动分类详情
     */
    @PreAuthorize("@ss.hasPermi('study:category:query')")
    @GetMapping(value = "/{categoryId}")
    public AjaxResult getInfo(@PathVariable Long categoryId)
    {
        return success(studyActivityCategoryService.selectStudyActivityCategoryById(categoryId));
    }

    /**
     * 新增活动分类
     */
    @PreAuthorize("@ss.hasPermi('study:category:add')")
    @Log(title = "活动分类", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StudyActivityCategory category)
    {
        category.setCreateBy(getUsername());
        return toAjax(studyActivityCategoryService.insertStudyActivityCategory(category));
    }

    /**
     * 修改活动分类
     */
    @PreAuthorize("@ss.hasPermi('study:category:edit')")
    @Log(title = "活动分类", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StudyActivityCategory category)
    {
        category.setUpdateBy(getUsername());
        return toAjax(studyActivityCategoryService.updateStudyActivityCategory(category));
    }

    /**
     * 删除活动分类
     */
    @PreAuthorize("@ss.hasPermi('study:category:remove')")
    @Log(title = "活动分类", businessType = BusinessType.DELETE)
    @DeleteMapping("/{categoryIds}")
    public AjaxResult remove(@PathVariable Long[] categoryIds)
    {
        return toAjax(studyActivityCategoryService.deleteStudyActivityCategoryByIds(categoryIds));
    }
}
