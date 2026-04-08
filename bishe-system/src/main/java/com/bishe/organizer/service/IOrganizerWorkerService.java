package com.bishe.organizer.service;

import java.util.List;
import com.bishe.organizer.domain.OrganizerWorker;

/**
 * 收纳服务-收纳师 服务层
 */
public interface IOrganizerWorkerService
{
    OrganizerWorker selectOrganizerWorkerById(Long workerId);

    OrganizerWorker selectOrganizerWorkerByUserId(Long userId);

    List<OrganizerWorker> selectOrganizerWorkerList(OrganizerWorker worker);

    List<OrganizerWorker> selectOrganizerWorkerListForApp(OrganizerWorker worker);

    int insertOrganizerWorker(OrganizerWorker worker);

    int updateOrganizerWorker(OrganizerWorker worker);

    int updateOrganizerWorkerStatus(OrganizerWorker worker);

    int updateOrganizerWorkerIncome(OrganizerWorker worker);

    int deleteOrganizerWorkerByIds(Long[] workerIds);

    int deleteOrganizerWorkerById(Long workerId);
}
