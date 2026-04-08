package com.bishe.organizer.mapper;

import java.util.List;
import com.bishe.organizer.domain.OrganizerWorker;

/**
 * 收纳服务-收纳师 Mapper接口
 */
public interface OrganizerWorkerMapper
{
    OrganizerWorker selectOrganizerWorkerById(Long workerId);

    OrganizerWorker selectOrganizerWorkerByUserId(Long userId);

    List<OrganizerWorker> selectOrganizerWorkerList(OrganizerWorker worker);

    List<OrganizerWorker> selectOrganizerWorkerListForApp(OrganizerWorker worker);

    int insertOrganizerWorker(OrganizerWorker worker);

    int updateOrganizerWorker(OrganizerWorker worker);

    int updateOrganizerWorkerStatus(OrganizerWorker worker);

    int updateOrganizerWorkerIncome(OrganizerWorker worker);

    int deleteOrganizerWorkerById(Long workerId);

    int deleteOrganizerWorkerByIds(Long[] workerIds);
}
