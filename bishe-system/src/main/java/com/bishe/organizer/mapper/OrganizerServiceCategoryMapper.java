package com.bishe.organizer.mapper;

import java.util.List;
import com.bishe.organizer.domain.OrganizerServiceCategory;

/**
 * 收纳服务-分类 Mapper接口
 */
public interface OrganizerServiceCategoryMapper
{
    OrganizerServiceCategory selectOrganizerServiceCategoryById(Long categoryId);

    List<OrganizerServiceCategory> selectOrganizerServiceCategoryList(OrganizerServiceCategory category);

    int insertOrganizerServiceCategory(OrganizerServiceCategory category);

    int updateOrganizerServiceCategory(OrganizerServiceCategory category);

    int deleteOrganizerServiceCategoryById(Long categoryId);

    int deleteOrganizerServiceCategoryByIds(Long[] categoryIds);
}
