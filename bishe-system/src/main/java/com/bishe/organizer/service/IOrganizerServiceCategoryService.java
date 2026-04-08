package com.bishe.organizer.service;

import java.util.List;
import com.bishe.organizer.domain.OrganizerServiceCategory;

/**
 * 收纳服务-分类 服务层
 */
public interface IOrganizerServiceCategoryService
{
    OrganizerServiceCategory selectOrganizerServiceCategoryById(Long categoryId);

    List<OrganizerServiceCategory> selectOrganizerServiceCategoryList(OrganizerServiceCategory category);

    int insertOrganizerServiceCategory(OrganizerServiceCategory category);

    int updateOrganizerServiceCategory(OrganizerServiceCategory category);

    int deleteOrganizerServiceCategoryByIds(Long[] categoryIds);

    int deleteOrganizerServiceCategoryById(Long categoryId);
}
