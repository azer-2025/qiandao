package com.bishe.organizer.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bishe.common.utils.StringUtils;
import com.bishe.organizer.domain.OrganizerServiceCategory;
import com.bishe.organizer.mapper.OrganizerServiceCategoryMapper;
import com.bishe.organizer.service.IOrganizerServiceCategoryService;

/**
 * 收纳服务-分类 服务层实现
 */
@Service
public class OrganizerServiceCategoryServiceImpl implements IOrganizerServiceCategoryService
{
    @Autowired
    private OrganizerServiceCategoryMapper categoryMapper;

    @Override
    public OrganizerServiceCategory selectOrganizerServiceCategoryById(Long categoryId)
    {
        return categoryMapper.selectOrganizerServiceCategoryById(categoryId);
    }

    @Override
    public List<OrganizerServiceCategory> selectOrganizerServiceCategoryList(OrganizerServiceCategory category)
    {
        return categoryMapper.selectOrganizerServiceCategoryList(category);
    }

    @Override
    public int insertOrganizerServiceCategory(OrganizerServiceCategory category)
    {
        if (StringUtils.isBlank(category.getStatus()))
        {
            category.setStatus("0");
        }
        if (category.getSortNum() == null)
        {
            category.setSortNum(0);
        }
        return categoryMapper.insertOrganizerServiceCategory(category);
    }

    @Override
    public int updateOrganizerServiceCategory(OrganizerServiceCategory category)
    {
        return categoryMapper.updateOrganizerServiceCategory(category);
    }

    @Override
    public int deleteOrganizerServiceCategoryByIds(Long[] categoryIds)
    {
        return categoryMapper.deleteOrganizerServiceCategoryByIds(categoryIds);
    }

    @Override
    public int deleteOrganizerServiceCategoryById(Long categoryId)
    {
        return categoryMapper.deleteOrganizerServiceCategoryById(categoryId);
    }
}
