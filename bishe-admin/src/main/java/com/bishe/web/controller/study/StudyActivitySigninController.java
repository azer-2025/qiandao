package com.bishe.web.controller.study;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.bishe.common.annotation.Log;
import com.bishe.common.core.controller.BaseController;
import com.bishe.common.core.domain.AjaxResult;
import com.bishe.common.core.page.TableDataInfo;
import com.bishe.common.enums.BusinessType;
import com.bishe.study.domain.StudyActivitySignin;
import com.bishe.study.service.IStudyActivitySigninService;

/**
 * 签到积分管理
 */
@RestController
@RequestMapping("/study/signin")
public class StudyActivitySigninController extends BaseController
{
    @Autowired
    private IStudyActivitySigninService studyActivitySigninService;

    /**
     * 查询签到积分记录列表
     */
    @PreAuthorize("@ss.hasPermi('study:signin:list')")
    @GetMapping("/list")
    public TableDataInfo list(StudyActivitySignin signin)
    {
        startPage();
        List<StudyActivitySignin> list = studyActivitySigninService.selectStudyActivitySigninList(signin);
        return getDataTable(list);
    }

    /**
     * 查询签到积分记录详情
     */
    @PreAuthorize("@ss.hasPermi('study:signin:query')")
    @GetMapping(value = "/{signinId}")
    public AjaxResult getInfo(@PathVariable Long signinId)
    {
        return success(studyActivitySigninService.selectStudyActivitySigninById(signinId));
    }

    /**
     * 积分调整
     */
    @PreAuthorize("@ss.hasPermi('study:signin:adjust')")
    @Log(title = "签到积分", businessType = BusinessType.UPDATE)
    @PutMapping("/adjust")
    public AjaxResult adjust(@RequestBody StudyActivitySignin signin)
    {
        signin.setAdjustFlag("Y");
        signin.setUpdateBy(getUsername());
        return toAjax(studyActivitySigninService.updateStudyActivitySignin(signin));
    }
}
