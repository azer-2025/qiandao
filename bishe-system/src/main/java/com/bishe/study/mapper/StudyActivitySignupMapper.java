package com.bishe.study.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.bishe.study.domain.StudyActivitySignup;

/**
 * 校园活动-报名记录 数据层
 */
public interface StudyActivitySignupMapper
{
    StudyActivitySignup selectStudyActivitySignupById(Long signupId);

    StudyActivitySignup selectStudyActivitySignupByActivityAndUser(@Param("activityId") Long activityId, @Param("userId") Long userId);

    List<StudyActivitySignup> selectStudyActivitySignupList(StudyActivitySignup signup);

    int insertStudyActivitySignup(StudyActivitySignup signup);

    int updateStudyActivitySignup(StudyActivitySignup signup);

    int deleteStudyActivitySignupById(Long signupId);

    int deleteStudyActivitySignupByIds(Long[] signupIds);

    Long countSignupByUser(@Param("userId") Long userId);

    Long countSignupByActivity(@Param("activityId") Long activityId);
}
