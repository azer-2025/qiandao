package com.bishe.study.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bishe.study.domain.StudyBanner;
import com.bishe.study.mapper.StudyBannerMapper;
import com.bishe.study.service.IStudyBannerService;

/**
 * 校园活动-轮播图 服务层实现
 */
@Service
public class StudyBannerServiceImpl implements IStudyBannerService
{
    @Autowired
    private StudyBannerMapper studyBannerMapper;

    @Override
    public StudyBanner selectStudyBannerById(Long bannerId)
    {
        return studyBannerMapper.selectStudyBannerById(bannerId);
    }

    @Override
    public List<StudyBanner> selectStudyBannerList(StudyBanner banner)
    {
        return studyBannerMapper.selectStudyBannerList(banner);
    }

    @Override
    public int insertStudyBanner(StudyBanner banner)
    {
        return studyBannerMapper.insertStudyBanner(banner);
    }

    @Override
    public int updateStudyBanner(StudyBanner banner)
    {
        return studyBannerMapper.updateStudyBanner(banner);
    }

    @Override
    public int deleteStudyBannerByIds(Long[] bannerIds)
    {
        return studyBannerMapper.deleteStudyBannerByIds(bannerIds);
    }

    @Override
    public int deleteStudyBannerById(Long bannerId)
    {
        return studyBannerMapper.deleteStudyBannerById(bannerId);
    }
}
