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
import com.bishe.study.domain.StudyBanner;
import com.bishe.study.service.IStudyBannerService;

/**
 * 轮播图管理
 */
@RestController
@RequestMapping("/study/banner")
public class StudyBannerController extends BaseController
{
    @Autowired
    private IStudyBannerService studyBannerService;

    /**
     * 查询轮播图列表
     */
    @PreAuthorize("@ss.hasPermi('study:banner:list')")
    @GetMapping("/list")
    public TableDataInfo list(StudyBanner banner)
    {
        startPage();
        List<StudyBanner> list = studyBannerService.selectStudyBannerList(banner);
        return getDataTable(list);
    }

    /**
     * 查询轮播图详情
     */
    @PreAuthorize("@ss.hasPermi('study:banner:query')")
    @GetMapping(value = "/{bannerId}")
    public AjaxResult getInfo(@PathVariable Long bannerId)
    {
        return success(studyBannerService.selectStudyBannerById(bannerId));
    }

    /**
     * 新增轮播图
     */
    @PreAuthorize("@ss.hasPermi('study:banner:add')")
    @Log(title = "轮播图管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StudyBanner banner)
    {
        banner.setCreateBy(getUsername());
        return toAjax(studyBannerService.insertStudyBanner(banner));
    }

    /**
     * 修改轮播图
     */
    @PreAuthorize("@ss.hasPermi('study:banner:edit')")
    @Log(title = "轮播图管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StudyBanner banner)
    {
        banner.setUpdateBy(getUsername());
        return toAjax(studyBannerService.updateStudyBanner(banner));
    }

    /**
     * 删除轮播图
     */
    @PreAuthorize("@ss.hasPermi('study:banner:remove')")
    @Log(title = "轮播图管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{bannerIds}")
    public AjaxResult remove(@PathVariable Long[] bannerIds)
    {
        return toAjax(studyBannerService.deleteStudyBannerByIds(bannerIds));
    }
}
