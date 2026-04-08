package com.bishe.study.mapper;

import java.util.List;
import com.bishe.study.domain.StudyPointRule;

/**
 * 校园活动-积分规则 数据层
 */
public interface StudyPointRuleMapper
{
    StudyPointRule selectStudyPointRuleById(Long ruleId);

    List<StudyPointRule> selectStudyPointRuleList(StudyPointRule rule);

    int insertStudyPointRule(StudyPointRule rule);

    int updateStudyPointRule(StudyPointRule rule);

    int deleteStudyPointRuleById(Long ruleId);

    int deleteStudyPointRuleByIds(Long[] ruleIds);
}
