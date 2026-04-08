package com.bishe.study.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bishe.study.domain.StudyActivityCategory;
import com.bishe.study.mapper.StudyActivityCategoryMapper;
import com.bishe.study.service.IStudyActivityCategoryService;

/**
 * 校园活动-活动分类 服务层实现
 */
@Service
public class StudyActivityCategoryServiceImpl implements IStudyActivityCategoryService
{
    @Autowired
    private StudyActivityCategoryMapper studyActivityCategoryMapper;

    @Override
    public StudyActivityCategory selectStudyActivityCategoryById(Long categoryId)
    {
        return studyActivityCategoryMapper.selectStudyActivityCategoryById(categoryId);
    }

    @Override
    public List<StudyActivityCategory> selectStudyActivityCategoryList(StudyActivityCategory category)
    {
        return studyActivityCategoryMapper.selectStudyActivityCategoryList(category);
    }

    @Override
    public int insertStudyActivityCategory(StudyActivityCategory category)
    {
        return studyActivityCategoryMapper.insertStudyActivityCategory(category);
    }

    @Override
    public int updateStudyActivityCategory(StudyActivityCategory category)
    {
        return studyActivityCategoryMapper.updateStudyActivityCategory(category);
    }

    @Override
    public int deleteStudyActivityCategoryByIds(Long[] categoryIds)
    {
        return studyActivityCategoryMapper.deleteStudyActivityCategoryByIds(categoryIds);
    }

    @Override
    public int deleteStudyActivityCategoryById(Long categoryId)
    {
        return studyActivityCategoryMapper.deleteStudyActivityCategoryById(categoryId);
    }
}
