package com.bishe.study.service;

import java.util.List;
import com.bishe.study.domain.StudyPointRule;

/**
 * 校园活动-积分规则 服务层
 */
public interface IStudyPointRuleService
{
    StudyPointRule selectStudyPointRuleById(Long ruleId);

    List<StudyPointRule> selectStudyPointRuleList(StudyPointRule rule);

    int insertStudyPointRule(StudyPointRule rule);

    int updateStudyPointRule(StudyPointRule rule);

    int deleteStudyPointRuleByIds(Long[] ruleIds);

    int deleteStudyPointRuleById(Long ruleId);
}
