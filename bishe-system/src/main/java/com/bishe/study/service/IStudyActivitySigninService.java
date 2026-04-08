package com.bishe.study.service;

import java.math.BigDecimal;
import java.util.List;
import com.bishe.study.domain.StudyActivitySignin;
import com.bishe.study.domain.vo.StudyLeaderboardVo;

/**
 * 校园活动-签到积分记录 服务层
 */
public interface IStudyActivitySigninService
{
    StudyActivitySignin selectStudyActivitySigninById(Long signinId);

    StudyActivitySignin selectStudyActivitySigninByActivityAndUser(Long activityId, Long userId);

    List<StudyActivitySignin> selectStudyActivitySigninList(StudyActivitySignin signin);

    int insertStudyActivitySignin(StudyActivitySignin signin);

    int updateStudyActivitySignin(StudyActivitySignin signin);

    int deleteStudyActivitySigninByIds(Long[] signinIds);

    int deleteStudyActivitySigninById(Long signinId);

    List<StudyLeaderboardVo> selectLeaderboard(Integer limit);

    BigDecimal sumPointsByUser(Long userId);

    BigDecimal sumTotalPoints();

    Long countSigninByUser(Long userId);

    Long countWarningByUser(Long userId);

    List<StudyActivitySignin> selectWarningListByUser(Long userId);
}
