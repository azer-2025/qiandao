package com.bishe.study.service;

import java.util.List;
import com.bishe.study.domain.StudyBanner;

/**
 * 校园活动-轮播图 服务层
 */
public interface IStudyBannerService
{
    StudyBanner selectStudyBannerById(Long bannerId);

    List<StudyBanner> selectStudyBannerList(StudyBanner banner);

    int insertStudyBanner(StudyBanner banner);

    int updateStudyBanner(StudyBanner banner);

    int deleteStudyBannerByIds(Long[] bannerIds);

    int deleteStudyBannerById(Long bannerId);
}
