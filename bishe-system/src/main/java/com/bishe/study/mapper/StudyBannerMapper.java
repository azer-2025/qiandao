package com.bishe.study.mapper;

import java.util.List;
import com.bishe.study.domain.StudyBanner;

/**
 * 校园活动-轮播图 数据层
 */
public interface StudyBannerMapper
{
    StudyBanner selectStudyBannerById(Long bannerId);

    List<StudyBanner> selectStudyBannerList(StudyBanner banner);

    int insertStudyBanner(StudyBanner banner);

    int updateStudyBanner(StudyBanner banner);

    int deleteStudyBannerById(Long bannerId);

    int deleteStudyBannerByIds(Long[] bannerIds);
}
