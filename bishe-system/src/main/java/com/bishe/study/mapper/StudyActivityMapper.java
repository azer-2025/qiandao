package com.bishe.study.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.bishe.study.domain.StudyActivity;

/**
 * 校园活动-活动 数据层
 */
public interface StudyActivityMapper
{
    StudyActivity selectStudyActivityById(Long activityId);

    List<StudyActivity> selectStudyActivityList(StudyActivity activity);

    List<StudyActivity> selectStudyActivityListForApp(StudyActivity activity);

    int insertStudyActivity(StudyActivity activity);

    int updateStudyActivity(StudyActivity activity);

    int deleteStudyActivityById(Long activityId);

    int deleteStudyActivityByIds(Long[] activityIds);

    int updateStudyActivityAudit(StudyActivity activity);

    int updateStudyActivityRecommend(@Param("activityId") Long activityId, @Param("recommend") String recommend);

    List<java.util.Map<String, Object>> selectCategoryStats();
}
