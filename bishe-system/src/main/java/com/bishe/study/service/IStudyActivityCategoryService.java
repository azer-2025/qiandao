package com.bishe.study.service;

import java.util.List;
import com.bishe.study.domain.StudyActivityCategory;

/**
 * 校园活动-活动分类 服务层
 */
public interface IStudyActivityCategoryService
{
    StudyActivityCategory selectStudyActivityCategoryById(Long categoryId);

    List<StudyActivityCategory> selectStudyActivityCategoryList(StudyActivityCategory category);

    int insertStudyActivityCategory(StudyActivityCategory category);

    int updateStudyActivityCategory(StudyActivityCategory category);

    int deleteStudyActivityCategoryByIds(Long[] categoryIds);

    int deleteStudyActivityCategoryById(Long categoryId);
}
