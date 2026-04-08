package com.bishe.web.controller.system;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.bishe.common.core.controller.BaseController;
import com.bishe.common.core.domain.AjaxResult;
import com.bishe.common.core.domain.entity.SysUser;
import com.bishe.study.domain.StudyActivity;
import com.bishe.study.domain.StudyActivitySignin;
import com.bishe.study.domain.StudyActivitySignup;
import com.bishe.study.mapper.StudyActivityMapper;
import com.bishe.study.mapper.StudyActivitySigninMapper;
import com.bishe.study.mapper.StudyActivitySignupMapper;
import com.bishe.system.mapper.SysUserMapper;

/**
 * 仪表盘统计
 */
@RestController
@RequestMapping("/system/dashboard")
public class DashboardController extends BaseController
{
    @Autowired
    private SysUserMapper userMapper;

    @Autowired
    private StudyActivityMapper activityMapper;

    @Autowired
    private StudyActivitySignupMapper signupMapper;

    @Autowired
    private StudyActivitySigninMapper signinMapper;

    @GetMapping("/statistics")
    public AjaxResult getStatistics()
    {
        Map<String, Object> data = new HashMap<>();
        
        // 核心统计
        data.put("userCount", userMapper.selectUserList(new SysUser()).size());
        data.put("activityCount", activityMapper.selectStudyActivityList(new StudyActivity()).size());
        data.put("signupCount", signupMapper.selectStudyActivitySignupList(new StudyActivitySignup()).size());
        data.put("signinCount", signinMapper.selectStudyActivitySigninList(new StudyActivitySignin()).size());
        
        // 活动分类分布 (用于饼图)
        data.put("categoryStats", activityMapper.selectCategoryStats());
        
        // 签到趋势 (用于折线图)
        data.put("signinTrend", signinMapper.selectSigninTrend());
        
        return success(data);
    }
}
