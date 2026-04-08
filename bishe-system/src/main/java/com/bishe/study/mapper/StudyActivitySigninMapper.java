package com.bishe.study.mapper;

import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.bishe.study.domain.StudyActivitySignin;
import com.bishe.study.domain.vo.StudyLeaderboardVo;

/**
 * 校园活动-签到积分记录 数据层
 */
public interface StudyActivitySigninMapper
{
    StudyActivitySignin selectStudyActivitySigninById(Long signinId);

    StudyActivitySignin selectStudyActivitySigninByActivityAndUser(@Param("activityId") Long activityId, @Param("userId") Long userId);

    List<StudyActivitySignin> selectStudyActivitySigninList(StudyActivitySignin signin);

    int insertStudyActivitySignin(StudyActivitySignin signin);

    int updateStudyActivitySignin(StudyActivitySignin signin);

    int deleteStudyActivitySigninById(Long signinId);

    int deleteStudyActivitySigninByIds(Long[] signinIds);

    List<StudyLeaderboardVo> selectLeaderboard(@Param("limit") Integer limit);

    BigDecimal sumPointsByUser(@Param("userId") Long userId);

    BigDecimal sumTotalPoints();

    Long countSigninByUser(@Param("userId") Long userId);

    Long countWarningByUser(@Param("userId") Long userId);

    List<StudyActivitySignin> selectWarningListByUser(@Param("userId") Long userId);

    List<java.util.Map<String, Object>> selectSigninTrend();
}
