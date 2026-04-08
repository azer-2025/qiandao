package com.bishe.organizer.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bishe.common.utils.StringUtils;
import com.bishe.organizer.domain.OrganizerTraining;
import com.bishe.organizer.mapper.OrganizerTrainingMapper;
import com.bishe.organizer.service.IOrganizerTrainingService;

/**
 * 收纳服务-培训资料 服务层实现
 */
@Service
public class OrganizerTrainingServiceImpl implements IOrganizerTrainingService
{
    @Autowired
    private OrganizerTrainingMapper trainingMapper;

    @Override
    public OrganizerTraining selectOrganizerTrainingById(Long trainingId)
    {
        return trainingMapper.selectOrganizerTrainingById(trainingId);
    }

    @Override
    public List<OrganizerTraining> selectOrganizerTrainingList(OrganizerTraining training)
    {
        return trainingMapper.selectOrganizerTrainingList(training);
    }

    @Override
    public int insertOrganizerTraining(OrganizerTraining training)
    {
        if (StringUtils.isBlank(training.getStatus()))
        {
            training.setStatus("0");
        }
        return trainingMapper.insertOrganizerTraining(training);
    }

    @Override
    public int updateOrganizerTraining(OrganizerTraining training)
    {
        return trainingMapper.updateOrganizerTraining(training);
    }

    @Override
    public int deleteOrganizerTrainingByIds(Long[] trainingIds)
    {
        return trainingMapper.deleteOrganizerTrainingByIds(trainingIds);
    }

    @Override
    public int deleteOrganizerTrainingById(Long trainingId)
    {
        return trainingMapper.deleteOrganizerTrainingById(trainingId);
    }
}
