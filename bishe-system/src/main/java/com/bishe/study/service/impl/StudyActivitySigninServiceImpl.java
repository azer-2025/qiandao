package com.bishe.study.service.impl;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bishe.study.domain.StudyActivitySignin;
import com.bishe.study.domain.vo.StudyLeaderboardVo;
import com.bishe.study.mapper.StudyActivitySigninMapper;
import com.bishe.study.service.IStudyActivitySigninService;

/**
 * 校园活动-签到积分记录 服务层实现
 */
@Service
public class StudyActivitySigninServiceImpl implements IStudyActivitySigninService
{
    @Autowired
    private StudyActivitySigninMapper studyActivitySigninMapper;

    @Override
    public StudyActivitySignin selectStudyActivitySigninById(Long signinId)
    {
        return studyActivitySigninMapper.selectStudyActivitySigninById(signinId);
    }

    @Override
    public StudyActivitySignin selectStudyActivitySigninByActivityAndUser(Long activityId, Long userId)
    {
        return studyActivitySigninMapper.selectStudyActivitySigninByActivityAndUser(activityId, userId);
    }

    @Override
    public List<StudyActivitySignin> selectStudyActivitySigninList(StudyActivitySignin signin)
    {
        return studyActivitySigninMapper.selectStudyActivitySigninList(signin);
    }

    @Override
    public int insertStudyActivitySignin(StudyActivitySignin signin)
    {
        return studyActivitySigninMapper.insertStudyActivitySignin(signin);
    }

    @Override
    public int updateStudyActivitySignin(StudyActivitySignin signin)
    {
        return studyActivitySigninMapper.updateStudyActivitySignin(signin);
    }

    @Override
    public int deleteStudyActivitySigninByIds(Long[] signinIds)
    {
        return studyActivitySigninMapper.deleteStudyActivitySigninByIds(signinIds);
    }

    @Override
    public int deleteStudyActivitySigninById(Long signinId)
    {
        return studyActivitySigninMapper.deleteStudyActivitySigninById(signinId);
    }

    @Override
    public List<StudyLeaderboardVo> selectLeaderboard(Integer limit)
    {
        return studyActivitySigninMapper.selectLeaderboard(limit);
    }

    @Override
    public BigDecimal sumPointsByUser(Long userId)
    {
        return studyActivitySigninMapper.sumPointsByUser(userId);
    }

    @Override
    public BigDecimal sumTotalPoints()
    {
        return studyActivitySigninMapper.sumTotalPoints();
    }

    @Override
    public Long countSigninByUser(Long userId)
    {
        return studyActivitySigninMapper.countSigninByUser(userId);
    }

    @Override
    public Long countWarningByUser(Long userId)
    {
        return studyActivitySigninMapper.countWarningByUser(userId);
    }

    @Override
    public List<StudyActivitySignin> selectWarningListByUser(Long userId)
    {
        return studyActivitySigninMapper.selectWarningListByUser(userId);
    }
}
