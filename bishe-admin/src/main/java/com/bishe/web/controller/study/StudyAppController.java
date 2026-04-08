package com.bishe.web.controller.study;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.bishe.common.annotation.Anonymous;
import com.bishe.common.core.controller.BaseController;
import com.bishe.common.core.domain.AjaxResult;
import com.bishe.common.core.domain.entity.SysUser;
import com.bishe.common.utils.DateUtils;
import com.bishe.common.utils.SecurityUtils;
import com.bishe.common.utils.StringUtils;
import com.bishe.study.domain.StudyActivity;
import com.bishe.study.domain.StudyActivityCategory;
import com.bishe.study.domain.StudyActivitySignin;
import com.bishe.study.domain.StudyActivitySignup;
import com.bishe.study.domain.StudyBanner;
import com.bishe.study.domain.StudyPointRule;
import com.bishe.study.domain.vo.StudyLeaderboardVo;
import com.bishe.study.domain.vo.StudyProfileVo;
import com.bishe.study.domain.vo.StudySigninRequest;
import com.bishe.system.domain.SysNotice;
import com.bishe.study.service.IStudyActivityCategoryService;
import com.bishe.study.service.IStudyActivityService;
import com.bishe.study.service.IStudyActivitySigninService;
import com.bishe.study.service.IStudyActivitySignupService;
import com.bishe.study.service.IStudyBannerService;
import com.bishe.study.service.IStudyPointRuleService;
import com.bishe.system.service.ISysNoticeService;
import com.bishe.system.service.ISysUserService;

/**
 * 用户端接口
 */
@RestController
@RequestMapping("/app")
public class StudyAppController extends BaseController
{
    @Autowired
    private IStudyBannerService studyBannerService;

    @Autowired
    private IStudyActivityService studyActivityService;

    @Autowired
    private IStudyActivityCategoryService studyActivityCategoryService;

    @Autowired
    private IStudyActivitySignupService studyActivitySignupService;

    @Autowired
    private IStudyActivitySigninService studyActivitySigninService;

    @Autowired
    private IStudyPointRuleService studyPointRuleService;

    @Autowired
    private ISysNoticeService sysNoticeService;

    @Autowired
    private ISysUserService sysUserService;

    private static final int SIGNIN_TICKET_INTERVAL_SECONDS = 180;

    private static final long SIGNIN_TICKET_ALLOW_DRIFT = 1L;

    @Value("${token.secret}")
    private String tokenSecret;

    /**
     * 首页数据：轮播、公告、推荐活动
     */
    @Anonymous
    @GetMapping("/home")
    public AjaxResult home()
    {
        StudyBanner bannerQuery = new StudyBanner();
        bannerQuery.setStatus("0");
        List<StudyBanner> banners = studyBannerService.selectStudyBannerList(bannerQuery);

        StudyActivity activityQuery = new StudyActivity();
        activityQuery.setRecommend("Y");
        List<StudyActivity> recommends = studyActivityService.selectStudyActivityListForApp(activityQuery);

        SysNotice noticeQuery = new SysNotice();
        noticeQuery.setStatus("0");

        Map<String, Object> data = new HashMap<>();
        data.put("banners", banners);
        data.put("recommends", recommends);
        data.put("notices", sysNoticeService.selectNoticeList(noticeQuery));
        return success(data);
    }

    /**
     * 公告详情
     */
    @Anonymous
    @GetMapping("/notices/{noticeId}")
    public AjaxResult getNotice(@PathVariable Long noticeId)
    {
        return success(sysNoticeService.selectNoticeById(noticeId));
    }

    /**
     * 活动列表
     */
    @Anonymous
    @GetMapping("/activities")
    public com.bishe.common.core.page.TableDataInfo activities(StudyActivity activity)
    {
        startPage();
        List<StudyActivity> list = studyActivityService.selectStudyActivityListForApp(activity);
        return getDataTable(list);
    }

    /**
     * 活动详情
     */
    @Anonymous
    @GetMapping("/activities/{activityId}")
    public AjaxResult activityDetail(@PathVariable Long activityId)
    {
        return success(studyActivityService.selectStudyActivityById(activityId));
    }

    /**
     * 活动报名
     */
    @PostMapping("/activities/{activityId}/signup")
    public AjaxResult signup(@PathVariable Long activityId)
    {
        Long userId = SecurityUtils.getUserId();
        StudyActivity activity = studyActivityService.selectStudyActivityById(activityId);
        if (activity == null)
        {
            return error("活动不存在");
        }
        if (!"1".equals(activity.getStatus()))
        {
            return error("活动未通过审核");
        }
        Date now = DateUtils.getNowDate();
        if (activity.getEndTime() != null && now.after(activity.getEndTime()))
        {
            return error("活动已结束");
        }
        if (activity.getCapacity() != null && activity.getCapacity() > 0)
        {
            Long count = studyActivitySignupService.countSignupByActivity(activityId);
            if (count != null && count >= activity.getCapacity())
            {
                return error("名额已满");
            }
        }
        StudyActivitySignup exist = studyActivitySignupService.selectStudyActivitySignupByActivityAndUser(activityId, userId);
        if (exist != null && "0".equals(exist.getStatus()))
        {
            return error("已报名该活动");
        }
        if (exist != null)
        {
            exist.setStatus("0");
            exist.setSignupTime(now);
            studyActivitySignupService.updateStudyActivitySignup(exist);
            return success("报名成功");
        }
        StudyActivitySignup signup = new StudyActivitySignup();
        signup.setActivityId(activityId);
        signup.setUserId(userId);
        signup.setStatus("0");
        signup.setSignupTime(now);
        signup.setCreateBy(SecurityUtils.getUsername());
        try
        {
            studyActivitySignupService.insertStudyActivitySignup(signup);
        }
        catch (DuplicateKeyException ex)
        {
            StudyActivitySignup latest = studyActivitySignupService.selectStudyActivitySignupByActivityAndUser(activityId, userId);
            if (latest != null && "0".equals(latest.getStatus()))
            {
                return error("已报名该活动");
            }
            if (latest != null)
            {
                latest.setStatus("0");
                latest.setSignupTime(now);
                studyActivitySignupService.updateStudyActivitySignup(latest);
            }
        }
        return success("报名成功");
    }

    /**
     * 扫码签到
     */
    @GetMapping("/activities/{activityId}/signin-ticket")
    public AjaxResult signinTicket(@PathVariable Long activityId)
    {
        StudyActivity activity = studyActivityService.selectStudyActivityById(activityId);
        if (activity == null)
        {
            return error("活动不存在");
        }
        if (!"1".equals(activity.getStatus()))
        {
            return error("活动未通过审核");
        }
        if (StringUtils.isBlank(activity.getSignCode()))
        {
            return error("活动未配置签到码");
        }

        long timeSlice = getCurrentTimeSlice();
        String ticket = buildSigninTicket(activityId, activity.getSignCode(), timeSlice);

        Map<String, Object> data = new HashMap<>();
        data.put("activityId", activityId);
        data.put("activityTitle", activity.getTitle());
        data.put("ticket", ticket);
        data.put("refreshIntervalSeconds", SIGNIN_TICKET_INTERVAL_SECONDS);
        data.put("expiresAt", (timeSlice + 1) * SIGNIN_TICKET_INTERVAL_SECONDS * 1000);
        data.put("serverTime", System.currentTimeMillis());
        return success(data);
    }

    @PostMapping("/activities/{activityId}/signin")
    public AjaxResult signin(@PathVariable Long activityId, @RequestBody StudySigninRequest request)
    {
        Long userId = SecurityUtils.getUserId();
        StudyActivity activity = studyActivityService.selectStudyActivityById(activityId);
        if (activity == null)
        {
            return error("活动不存在");
        }
        if (!"1".equals(activity.getStatus()))
        {
            return error("活动未通过审核");
        }
        StudyActivitySignup signup = studyActivitySignupService.selectStudyActivitySignupByActivityAndUser(activityId, userId);
        if (signup == null || !"0".equals(signup.getStatus()))
        {
            return error("请先报名后签到");
        }
        if (request == null)
        {
            return error("签到参数不能为空");
        }
        String dynamicTicket = StringUtils.trimToEmpty(request.getDynamicTicket());
        if (StringUtils.isNotEmpty(dynamicTicket))
        {
            if (!verifySigninTicket(activityId, activity.getSignCode(), dynamicTicket))
            {
                return error("动态二维码已过期，请重新扫码");
            }
        }
        else
        {
            if (StringUtils.isBlank(request.getSignCode()))
            {
                return error("签到码不能为空");
            }
            if (!request.getSignCode().equalsIgnoreCase(activity.getSignCode()))
            {
                return error("签到码错误");
            }
        }
        StudyActivitySignin exist = studyActivitySigninService.selectStudyActivitySigninByActivityAndUser(activityId, userId);
        if (exist != null)
        {
            return error("已签到，请勿重复");
        }
        Date now = DateUtils.getNowDate();
        if (activity.getSignStartTime() != null && now.before(activity.getSignStartTime()))
        {
            return error("未到签到时间");
        }
        String status = "0";
        if (activity.getSignEndTime() != null && now.after(activity.getSignEndTime()))
        {
            status = "1";
        }
        if (activity.getLatitude() != null && activity.getLongitude() != null
            && request.getLatitude() != null && request.getLongitude() != null)
        {
            double distance = calcDistance(activity.getLatitude().doubleValue(), activity.getLongitude().doubleValue(),
                request.getLatitude().doubleValue(), request.getLongitude().doubleValue());
            int radius = activity.getRadius() == null ? 200 : activity.getRadius();
            if (distance > radius)
            {
                return error("不在签到范围内");
            }
        }
        StudyActivityCategory category = studyActivityCategoryService.selectStudyActivityCategoryById(activity.getCategoryId());
        StudyPointRule rule = null;
        if (activity.getRuleId() != null)
        {
            rule = studyPointRuleService.selectStudyPointRuleById(activity.getRuleId());
        }
        
        // 1. 确定权重系数：优先使用积分规则权重，其次使用分类权重，最后默认1.0
        BigDecimal weight = BigDecimal.ONE;
        if (rule != null && rule.getWeight() != null) {
            weight = rule.getWeight();
        } else if (category != null && category.getPointWeight() != null) {
            weight = category.getPointWeight();
        }
        
        // 2. 确定基础积分：优先使用活动自定义积分，其次使用规则基础分
        BigDecimal base = activity.getCreditPoints();
        if (base == null || base.compareTo(BigDecimal.ZERO) == 0)
        {
            base = (rule != null && rule.getBasePoints() != null) ? rule.getBasePoints() : BigDecimal.ZERO;
        }
        
        // 3. 计算最终积分 = 基础分 * 权重
        BigDecimal points = base.multiply(weight).setScale(2, RoundingMode.HALF_UP);

        StudyActivitySignin signin = new StudyActivitySignin();
        signin.setActivityId(activityId);
        signin.setUserId(userId);
        signin.setSigninTime(now);
        signin.setSignLatitude(request.getLatitude());
        signin.setSignLongitude(request.getLongitude());
        signin.setStatus(status);
        signin.setPointValue(points);
        signin.setAdjustFlag("N");
        signin.setCreateBy(SecurityUtils.getUsername());
        studyActivitySigninService.insertStudyActivitySignin(signin);
        
        return success("签到成功，获得积分：" + points);
    }

    /**
     * 积分排行榜
     */
    @Anonymous
    @GetMapping("/leaderboard")
    public AjaxResult leaderboard(Integer limit)
    {
        int top = limit == null ? 20 : limit;
        List<StudyLeaderboardVo> list = studyActivitySigninService.selectLeaderboard(top);
        AjaxResult ajax = AjaxResult.success(list);
        ajax.put("totalPoints", studyActivitySigninService.sumTotalPoints());
        return ajax;
    }

    /**
     * 个人中心
     */
    @GetMapping("/profile")
    public AjaxResult profile()
    {
        Long userId = SecurityUtils.getUserId();
        SysUser user = sysUserService.selectUserById(userId);
        StudyProfileVo profile = new StudyProfileVo();
        if (user != null)
        {
            profile.setUserId(user.getUserId());
            profile.setUserName(user.getUserName());
            profile.setNickName(user.getNickName());
            profile.setAvatar(user.getAvatar());
            profile.setPhonenumber(user.getPhonenumber());
            profile.setEmail(user.getEmail());
        }
        profile.setSignupCount(studyActivitySignupService.countSignupByUser(userId));
        profile.setSigninCount(studyActivitySigninService.countSigninByUser(userId));
        profile.setWarningCount(studyActivitySigninService.countWarningByUser(userId));
        profile.setTotalPoints(studyActivitySigninService.sumPointsByUser(userId));
        return success(profile);
    }

    /**
     * 我的报名计划
     */
    @GetMapping("/signups")
    public com.bishe.common.core.page.TableDataInfo signups(StudyActivitySignup query)
    {
        Long userId = SecurityUtils.getUserId();
        query.setUserId(userId);
        startPage();
        List<StudyActivitySignup> list = studyActivitySignupService.selectStudyActivitySignupList(query);
        return getDataTable(list);
    }

    /**
     * 取消报名
     */
    @PutMapping("/signups/{signupId}/cancel")
    public AjaxResult cancelSignup(@PathVariable Long signupId)
    {
        Long userId = SecurityUtils.getUserId();
        StudyActivitySignup signup = studyActivitySignupService.selectStudyActivitySignupById(signupId);
        if (signup == null || !userId.equals(signup.getUserId()))
        {
            return error("报名记录不存在");
        }
        StudyActivitySignin signin = studyActivitySigninService.selectStudyActivitySigninByActivityAndUser(signup.getActivityId(), userId);
        if (signin != null)
        {
            return error("已签到不可取消");
        }
        if ("1".equals(signup.getStatus()))
        {
            return success("已取消");
        }
        signup.setStatus("1");
        studyActivitySignupService.updateStudyActivitySignup(signup);
        return success("取消成功");
    }

    /**
     * 签到预警记录
     */
    @GetMapping("/signins/warnings")
    public AjaxResult warningSignins()
    {
        Long userId = SecurityUtils.getUserId();
        List<StudyActivitySignin> list = studyActivitySigninService.selectWarningListByUser(userId);
        return success(list);
    }

    private long getCurrentTimeSlice()
    {
        return System.currentTimeMillis() / 1000 / SIGNIN_TICKET_INTERVAL_SECONDS;
    }

    private boolean verifySigninTicket(Long activityId, String signCode, String ticket)
    {
        if (StringUtils.isBlank(signCode) || StringUtils.isBlank(ticket))
        {
            return false;
        }
        String[] parts = ticket.split("\\.");
        if (parts.length != 2)
        {
            return false;
        }

        long ticketSlice;
        try
        {
            ticketSlice = Long.parseLong(parts[0]);
        }
        catch (NumberFormatException ex)
        {
            return false;
        }

        long currentSlice = getCurrentTimeSlice();
        if (Math.abs(currentSlice - ticketSlice) > SIGNIN_TICKET_ALLOW_DRIFT)
        {
            return false;
        }

        String expectedTicket = buildSigninTicket(activityId, signCode, ticketSlice);
        return MessageDigest.isEqual(expectedTicket.getBytes(StandardCharsets.UTF_8), ticket.getBytes(StandardCharsets.UTF_8));
    }

    private String buildSigninTicket(Long activityId, String signCode, long timeSlice)
    {
        String payload = activityId + ":" + timeSlice + ":" + StringUtils.trimToEmpty(signCode);
        byte[] signBytes = hmacSha256(payload);
        String signature = Base64.getUrlEncoder().withoutPadding().encodeToString(signBytes);
        String shortSignature = signature.length() > 16 ? signature.substring(0, 16) : signature;
        return timeSlice + "." + shortSignature;
    }

    private byte[] hmacSha256(String payload)
    {
        try
        {
            Mac mac = Mac.getInstance("HmacSHA256");
            SecretKeySpec secretKeySpec = new SecretKeySpec((tokenSecret + ":signin-ticket").getBytes(StandardCharsets.UTF_8), "HmacSHA256");
            mac.init(secretKeySpec);
            return mac.doFinal(payload.getBytes(StandardCharsets.UTF_8));
        }
        catch (GeneralSecurityException ex)
        {
            throw new IllegalStateException("构建签到票据失败", ex);
        }
    }

    private double calcDistance(double lat1, double lon1, double lat2, double lon2)
    {
        double radius = 6371000.0;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
            + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
            * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return radius * c;
    }
}
