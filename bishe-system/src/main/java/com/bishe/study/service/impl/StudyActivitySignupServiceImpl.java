package com.bishe.study.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bishe.study.domain.StudyActivitySignup;
import com.bishe.study.mapper.StudyActivitySignupMapper;
import com.bishe.study.service.IStudyActivitySignupService;

/**
 * 校园活动-报名记录 服务层实现
 */
@Service
public class StudyActivitySignupServiceImpl implements IStudyActivitySignupService
{
    @Autowired
    private StudyActivitySignupMapper studyActivitySignupMapper;

    @Override
    public StudyActivitySignup selectStudyActivitySignupById(Long signupId)
    {
        return studyActivitySignupMapper.selectStudyActivitySignupById(signupId);
    }

    @Override
    public StudyActivitySignup selectStudyActivitySignupByActivityAndUser(Long activityId, Long userId)
    {
        return studyActivitySignupMapper.selectStudyActivitySignupByActivityAndUser(activityId, userId);
    }

    @Override
    public List<StudyActivitySignup> selectStudyActivitySignupList(StudyActivitySignup signup)
    {
        return studyActivitySignupMapper.selectStudyActivitySignupList(signup);
    }

    @Override
    public int insertStudyActivitySignup(StudyActivitySignup signup)
    {
        return studyActivitySignupMapper.insertStudyActivitySignup(signup);
    }

    @Override
    public int updateStudyActivitySignup(StudyActivitySignup signup)
    {
        return studyActivitySignupMapper.updateStudyActivitySignup(signup);
    }

    @Override
    public int deleteStudyActivitySignupByIds(Long[] signupIds)
    {
        return studyActivitySignupMapper.deleteStudyActivitySignupByIds(signupIds);
    }

    @Override
    public int deleteStudyActivitySignupById(Long signupId)
    {
        return studyActivitySignupMapper.deleteStudyActivitySignupById(signupId);
    }

    @Override
    public Long countSignupByUser(Long userId)
    {
        return studyActivitySignupMapper.countSignupByUser(userId);
    }

    @Override
    public Long countSignupByActivity(Long activityId)
    {
        return studyActivitySignupMapper.countSignupByActivity(activityId);
    }
}
