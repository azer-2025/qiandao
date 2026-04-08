package com.bishe.study.service;

import java.util.List;
import com.bishe.study.domain.StudyActivitySignup;

/**
 * 校园活动-报名记录 服务层
 */
public interface IStudyActivitySignupService
{
    StudyActivitySignup selectStudyActivitySignupById(Long signupId);

    StudyActivitySignup selectStudyActivitySignupByActivityAndUser(Long activityId, Long userId);

    List<StudyActivitySignup> selectStudyActivitySignupList(StudyActivitySignup signup);

    int insertStudyActivitySignup(StudyActivitySignup signup);

    int updateStudyActivitySignup(StudyActivitySignup signup);

    int deleteStudyActivitySignupByIds(Long[] signupIds);

    int deleteStudyActivitySignupById(Long signupId);

    Long countSignupByUser(Long userId);

    Long countSignupByActivity(Long activityId);
}
