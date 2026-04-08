package com.bishe.organizer.service;

import java.util.List;
import com.bishe.organizer.domain.OrganizerPriceRule;

/**
 * 收纳服务-价格体系 服务层
 */
public interface IOrganizerPriceRuleService
{
    OrganizerPriceRule selectOrganizerPriceRuleById(Long ruleId);

    List<OrganizerPriceRule> selectOrganizerPriceRuleList(OrganizerPriceRule rule);

    int insertOrganizerPriceRule(OrganizerPriceRule rule);

    int updateOrganizerPriceRule(OrganizerPriceRule rule);

    int deleteOrganizerPriceRuleByIds(Long[] ruleIds);

    int deleteOrganizerPriceRuleById(Long ruleId);
}
