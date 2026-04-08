package com.bishe.study.mapper;

import java.util.List;
import com.bishe.study.domain.StudyActivityCategory;

/**
 * 校园活动-活动分类 数据层
 */
public interface StudyActivityCategoryMapper
{
    StudyActivityCategory selectStudyActivityCategoryById(Long categoryId);

    List<StudyActivityCategory> selectStudyActivityCategoryList(StudyActivityCategory category);

    int insertStudyActivityCategory(StudyActivityCategory category);

    int updateStudyActivityCategory(StudyActivityCategory category);

    int deleteStudyActivityCategoryById(Long categoryId);

    int deleteStudyActivityCategoryByIds(Long[] categoryIds);
}
