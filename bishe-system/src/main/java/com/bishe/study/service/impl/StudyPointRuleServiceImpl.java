package com.bishe.study.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bishe.study.domain.StudyPointRule;
import com.bishe.study.mapper.StudyPointRuleMapper;
import com.bishe.study.service.IStudyPointRuleService;

/**
 * 校园活动-积分规则 服务层实现
 */
@Service
public class StudyPointRuleServiceImpl implements IStudyPointRuleService
{
    @Autowired
    private StudyPointRuleMapper studyPointRuleMapper;

    @Override
    public StudyPointRule selectStudyPointRuleById(Long ruleId)
    {
        return studyPointRuleMapper.selectStudyPointRuleById(ruleId);
    }

    @Override
    public List<StudyPointRule> selectStudyPointRuleList(StudyPointRule rule)
    {
        return studyPointRuleMapper.selectStudyPointRuleList(rule);
    }

    @Override
    public int insertStudyPointRule(StudyPointRule rule)
    {
        return studyPointRuleMapper.insertStudyPointRule(rule);
    }

    @Override
    public int updateStudyPointRule(StudyPointRule rule)
    {
        return studyPointRuleMapper.updateStudyPointRule(rule);
    }

    @Override
    public int deleteStudyPointRuleByIds(Long[] ruleIds)
    {
        return studyPointRuleMapper.deleteStudyPointRuleByIds(ruleIds);
    }

    @Override
    public int deleteStudyPointRuleById(Long ruleId)
    {
        return studyPointRuleMapper.deleteStudyPointRuleById(ruleId);
    }
}
