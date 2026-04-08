package com.bishe.study.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bishe.common.utils.StringUtils;
import com.bishe.common.utils.uuid.IdUtils;
import com.bishe.study.domain.StudyActivity;
import com.bishe.study.mapper.StudyActivityMapper;
import com.bishe.study.service.IStudyActivityService;

/**
 * 校园活动-活动 服务层实现
 */
@Service
public class StudyActivityServiceImpl implements IStudyActivityService
{
    @Autowired
    private StudyActivityMapper studyActivityMapper;

    @Override
    public StudyActivity selectStudyActivityById(Long activityId)
    {
        return studyActivityMapper.selectStudyActivityById(activityId);
    }

    @Override
    public List<StudyActivity> selectStudyActivityList(StudyActivity activity)
    {
        return studyActivityMapper.selectStudyActivityList(activity);
    }

    @Override
    public List<StudyActivity> selectStudyActivityListForApp(StudyActivity activity)
    {
        return studyActivityMapper.selectStudyActivityListForApp(activity);
    }

    @Override
    public int insertStudyActivity(StudyActivity activity)
    {
        // 生成10位随机数字编号
        long randomId = (long) ((Math.random() * 9 + 1) * 1000000000L);
        activity.setActivityId(randomId);
        
        if (StringUtils.isBlank(activity.getStatus()))
        {
            activity.setStatus("0");
        }
        if (StringUtils.isBlank(activity.getSignCode()))
        {
            activity.setSignCode(IdUtils.fastSimpleUUID().substring(0, 8).toUpperCase());
        }
        if (StringUtils.isBlank(activity.getRecommend()))
        {
            activity.setRecommend("N");
        }
        if (StringUtils.isBlank(activity.getRecommendTop()))
        {
            activity.setRecommendTop("N");
        }
        if (activity.getRecommendSort() == null)
        {
            activity.setRecommendSort(0);
        }
        if (activity.getCapacity() == null)
        {
            activity.setCapacity(0);
        }
        return studyActivityMapper.insertStudyActivity(activity);
    }

    @Override
    public int updateStudyActivity(StudyActivity activity)
    {
        if (StringUtils.isBlank(activity.getSignCode()))
        {
            activity.setSignCode(IdUtils.fastSimpleUUID().substring(0, 8).toUpperCase());
        }
        return studyActivityMapper.updateStudyActivity(activity);
    }

    @Override
    public int deleteStudyActivityByIds(Long[] activityIds)
    {
        return studyActivityMapper.deleteStudyActivityByIds(activityIds);
    }

    @Override
    public int deleteStudyActivityById(Long activityId)
    {
        return studyActivityMapper.deleteStudyActivityById(activityId);
    }

    @Override
    public int auditStudyActivity(StudyActivity activity)
    {
        activity.setAuditTime(new java.util.Date());
        return studyActivityMapper.updateStudyActivityAudit(activity);
    }

    @Override
    public int updateStudyActivityRecommend(Long activityId, String recommend)
    {
        return studyActivityMapper.updateStudyActivityRecommend(activityId, recommend);
    }
}
