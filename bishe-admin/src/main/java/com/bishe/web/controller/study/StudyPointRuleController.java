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
import com.bishe.study.domain.StudyPointRule;
import com.bishe.study.service.IStudyPointRuleService;

/**
 * 积分规则管理
 */
@RestController
@RequestMapping("/study/rule")
public class StudyPointRuleController extends BaseController
{
    @Autowired
    private IStudyPointRuleService studyPointRuleService;

    /**
     * 查询积分规则列表
     */
    @PreAuthorize("@ss.hasPermi('study:rule:list')")
    @GetMapping("/list")
    public TableDataInfo list(StudyPointRule rule)
    {
        startPage();
        List<StudyPointRule> list = studyPointRuleService.selectStudyPointRuleList(rule);
        return getDataTable(list);
    }

    /**
     * 查询积分规则详情
     */
    @PreAuthorize("@ss.hasPermi('study:rule:query')")
    @GetMapping(value = "/{ruleId}")
    public AjaxResult getInfo(@PathVariable Long ruleId)
    {
        return success(studyPointRuleService.selectStudyPointRuleById(ruleId));
    }

    /**
     * 新增积分规则
     */
    @PreAuthorize("@ss.hasPermi('study:rule:add')")
    @Log(title = "积分规则", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StudyPointRule rule)
    {
        rule.setCreateBy(getUsername());
        return toAjax(studyPointRuleService.insertStudyPointRule(rule));
    }

    /**
     * 修改积分规则
     */
    @PreAuthorize("@ss.hasPermi('study:rule:edit')")
    @Log(title = "积分规则", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StudyPointRule rule)
    {
        rule.setUpdateBy(getUsername());
        return toAjax(studyPointRuleService.updateStudyPointRule(rule));
    }

    /**
     * 删除积分规则
     */
    @PreAuthorize("@ss.hasPermi('study:rule:remove')")
    @Log(title = "积分规则", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ruleIds}")
    public AjaxResult remove(@PathVariable Long[] ruleIds)
    {
        return toAjax(studyPointRuleService.deleteStudyPointRuleByIds(ruleIds));
    }
}
