package com.bishe.organizer.service;

import java.util.List;
import com.bishe.organizer.domain.OrganizerTraining;

/**
 * 收纳服务-培训资料 服务层
 */
public interface IOrganizerTrainingService
{
    OrganizerTraining selectOrganizerTrainingById(Long trainingId);

    List<OrganizerTraining> selectOrganizerTrainingList(OrganizerTraining training);

    int insertOrganizerTraining(OrganizerTraining training);

    int updateOrganizerTraining(OrganizerTraining training);

    int deleteOrganizerTrainingByIds(Long[] trainingIds);

    int deleteOrganizerTrainingById(Long trainingId);
}
