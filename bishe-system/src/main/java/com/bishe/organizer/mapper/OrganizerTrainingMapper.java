package com.bishe.organizer.mapper;

import java.util.List;
import com.bishe.organizer.domain.OrganizerTraining;

/**
 * 收纳服务-培训资料 Mapper接口
 */
public interface OrganizerTrainingMapper
{
    OrganizerTraining selectOrganizerTrainingById(Long trainingId);

    List<OrganizerTraining> selectOrganizerTrainingList(OrganizerTraining training);

    int insertOrganizerTraining(OrganizerTraining training);

    int updateOrganizerTraining(OrganizerTraining training);

    int deleteOrganizerTrainingById(Long trainingId);

    int deleteOrganizerTrainingByIds(Long[] trainingIds);
}
