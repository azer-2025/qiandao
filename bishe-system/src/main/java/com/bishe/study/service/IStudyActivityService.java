package com.bishe.study.service;

import java.util.List;
import com.bishe.study.domain.StudyActivity;

/**
 * 校园活动-活动 服务层
 */
public interface IStudyActivityService
{
    StudyActivity selectStudyActivityById(Long activityId);

    List<StudyActivity> selectStudyActivityList(StudyActivity activity);

    List<StudyActivity> selectStudyActivityListForApp(StudyActivity activity);

    int insertStudyActivity(StudyActivity activity);

    int updateStudyActivity(StudyActivity activity);

    int deleteStudyActivityByIds(Long[] activityIds);

    int deleteStudyActivityById(Long activityId);

    int auditStudyActivity(StudyActivity activity);

    int updateStudyActivityRecommend(Long activityId, String recommend);
}
