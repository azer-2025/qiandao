package com.bishe.organizer.service.impl;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bishe.common.utils.StringUtils;
import com.bishe.organizer.domain.OrganizerWorker;
import com.bishe.organizer.mapper.OrganizerWorkerMapper;
import com.bishe.organizer.service.IOrganizerWorkerService;

/**
 * 收纳服务-收纳师 服务层实现
 */
@Service
public class OrganizerWorkerServiceImpl implements IOrganizerWorkerService
{
    @Autowired
    private OrganizerWorkerMapper workerMapper;

    @Override
    public OrganizerWorker selectOrganizerWorkerById(Long workerId)
    {
        return workerMapper.selectOrganizerWorkerById(workerId);
    }

    @Override
    public OrganizerWorker selectOrganizerWorkerByUserId(Long userId)
    {
        return workerMapper.selectOrganizerWorkerByUserId(userId);
    }

    @Override
    public List<OrganizerWorker> selectOrganizerWorkerList(OrganizerWorker worker)
    {
        return workerMapper.selectOrganizerWorkerList(worker);
    }

    @Override
    public List<OrganizerWorker> selectOrganizerWorkerListForApp(OrganizerWorker worker)
    {
        return workerMapper.selectOrganizerWorkerListForApp(worker);
    }

    @Override
    public int insertOrganizerWorker(OrganizerWorker worker)
    {
        if (StringUtils.isBlank(worker.getStatus()))
        {
            worker.setStatus("0");
        }
        if (worker.getRating() == null)
        {
            worker.setRating(new BigDecimal("5.00"));
        }
        if (worker.getOrderCount() == null)
        {
            worker.setOrderCount(0);
        }
        if (worker.getCompletedCount() == null)
        {
            worker.setCompletedCount(0);
        }
        if (worker.getCancelCount() == null)
        {
            worker.setCancelCount(0);
        }
        if (worker.getTotalIncome() == null)
        {
            worker.setTotalIncome(BigDecimal.ZERO);
        }
        if (worker.getBalance() == null)
        {
            worker.setBalance(BigDecimal.ZERO);
        }
        return workerMapper.insertOrganizerWorker(worker);
    }

    @Override
    public int updateOrganizerWorker(OrganizerWorker worker)
    {
        return workerMapper.updateOrganizerWorker(worker);
    }

    @Override
    public int updateOrganizerWorkerStatus(OrganizerWorker worker)
    {
        return workerMapper.updateOrganizerWorkerStatus(worker);
    }

    @Override
    public int updateOrganizerWorkerIncome(OrganizerWorker worker)
    {
        return workerMapper.updateOrganizerWorkerIncome(worker);
    }

    @Override
    public int deleteOrganizerWorkerByIds(Long[] workerIds)
    {
        return workerMapper.deleteOrganizerWorkerByIds(workerIds);
    }

    @Override
    public int deleteOrganizerWorkerById(Long workerId)
    {
        return workerMapper.deleteOrganizerWorkerById(workerId);
    }
}
