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
import com.bishe.study.domain.StudyActivity;
import com.bishe.study.domain.StudyPointRule;
import com.bishe.study.service.IStudyActivityService;
import com.bishe.study.service.IStudyPointRuleService;

/**
 * 活动管理
 */
@RestController
@RequestMapping("/study/activity")
public class StudyActivityController extends BaseController
{
    @Autowired
    private IStudyActivityService studyActivityService;

    @Autowired
    private IStudyPointRuleService studyPointRuleService;

    /**
     * 查询活动列表
     */
    @PreAuthorize("@ss.hasPermi('study:activity:list')")
    @GetMapping("/list")
    public TableDataInfo list(StudyActivity activity)
    {
        startPage();
        List<StudyActivity> list = studyActivityService.selectStudyActivityList(activity);
        return getDataTable(list);
    }

    /**
     * 查询活动详情
     */
    @PreAuthorize("@ss.hasPermi('study:activity:query')")
    @GetMapping(value = "/{activityId}")
    public AjaxResult getInfo(@PathVariable Long activityId)
    {
        return success(studyActivityService.selectStudyActivityById(activityId));
    }

    /**
     * 新增活动
     */
    @PreAuthorize("@ss.hasPermi('study:activity:add')")
    @Log(title = "活动管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StudyActivity activity)
    {
        if (!checkRuleValid(activity.getRuleId()))
        {
            return error("所选积分规则不可用");
        }
        activity.setCreateBy(getUsername());
        return toAjax(studyActivityService.insertStudyActivity(activity));
    }

    /**
     * 修改活动
     */
    @PreAuthorize("@ss.hasPermi('study:activity:edit')")
    @Log(title = "活动管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StudyActivity activity)
    {
        if (!checkRuleValid(activity.getRuleId()))
        {
            return error("所选积分规则不可用");
        }
        activity.setUpdateBy(getUsername());
        return toAjax(studyActivityService.updateStudyActivity(activity));
    }

    /**
     * 删除活动
     */
    @PreAuthorize("@ss.hasPermi('study:activity:remove')")
    @Log(title = "活动管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{activityIds}")
    public AjaxResult remove(@PathVariable Long[] activityIds)
    {
        return toAjax(studyActivityService.deleteStudyActivityByIds(activityIds));
    }

    /**
     * 审核活动
     */
    @PreAuthorize("@ss.hasPermi('study:activity:audit')")
    @Log(title = "活动管理", businessType = BusinessType.UPDATE)
    @PutMapping("/audit")
    public AjaxResult audit(@RequestBody StudyActivity activity)
    {
        activity.setAuditBy(getUsername());
        return toAjax(studyActivityService.auditStudyActivity(activity));
    }

    /**
     * 推荐活动
     */
    @PreAuthorize("@ss.hasPermi('study:activity:recommend')")
    @Log(title = "活动管理", businessType = BusinessType.UPDATE)
    @PutMapping("/{activityId}/recommend/{recommend}")
    public AjaxResult recommend(@PathVariable Long activityId, @PathVariable String recommend)
    {
        return toAjax(studyActivityService.updateStudyActivityRecommend(activityId, recommend));
    }

    private boolean checkRuleValid(Long ruleId)
    {
        if (ruleId == null)
        {
            return true;
        }
        StudyPointRule rule = studyPointRuleService.selectStudyPointRuleById(ruleId);
        return rule != null && "0".equals(rule.getStatus());
    }
}
