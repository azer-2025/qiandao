package com.bishe.organizer.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bishe.common.utils.StringUtils;
import com.bishe.organizer.domain.OrganizerPriceRule;
import com.bishe.organizer.mapper.OrganizerPriceRuleMapper;
import com.bishe.organizer.service.IOrganizerPriceRuleService;

/**
 * 收纳服务-价格体系 服务层实现
 */
@Service
public class OrganizerPriceRuleServiceImpl implements IOrganizerPriceRuleService
{
    @Autowired
    private OrganizerPriceRuleMapper ruleMapper;

    @Override
    public OrganizerPriceRule selectOrganizerPriceRuleById(Long ruleId)
    {
        return ruleMapper.selectOrganizerPriceRuleById(ruleId);
    }

    @Override
    public List<OrganizerPriceRule> selectOrganizerPriceRuleList(OrganizerPriceRule rule)
    {
        return ruleMapper.selectOrganizerPriceRuleList(rule);
    }

    @Override
    public int insertOrganizerPriceRule(OrganizerPriceRule rule)
    {
        if (StringUtils.isBlank(rule.getStatus()))
        {
            rule.setStatus("0");
        }
        return ruleMapper.insertOrganizerPriceRule(rule);
    }

    @Override
    public int updateOrganizerPriceRule(OrganizerPriceRule rule)
    {
        return ruleMapper.updateOrganizerPriceRule(rule);
    }

    @Override
    public int deleteOrganizerPriceRuleByIds(Long[] ruleIds)
    {
        return ruleMapper.deleteOrganizerPriceRuleByIds(ruleIds);
    }

    @Override
    public int deleteOrganizerPriceRuleById(Long ruleId)
    {
        return ruleMapper.deleteOrganizerPriceRuleById(ruleId);
    }
}
