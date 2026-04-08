package com.bishe.organizer.mapper;

import java.util.List;
import com.bishe.organizer.domain.OrganizerPriceRule;

/**
 * 收纳服务-价格体系 Mapper接口
 */
public interface OrganizerPriceRuleMapper
{
    OrganizerPriceRule selectOrganizerPriceRuleById(Long ruleId);

    List<OrganizerPriceRule> selectOrganizerPriceRuleList(OrganizerPriceRule rule);

    int insertOrganizerPriceRule(OrganizerPriceRule rule);

    int updateOrganizerPriceRule(OrganizerPriceRule rule);

    int deleteOrganizerPriceRuleById(Long ruleId);

    int deleteOrganizerPriceRuleByIds(Long[] ruleIds);
}
