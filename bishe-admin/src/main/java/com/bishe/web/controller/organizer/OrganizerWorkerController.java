package com.bishe.web.controller.organizer;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.bishe.common.core.controller.BaseController;
import com.bishe.common.core.domain.AjaxResult;
import com.bishe.common.core.page.TableDataInfo;
import com.bishe.common.utils.SecurityUtils;
import com.bishe.organizer.domain.OrganizerWorker;
import com.bishe.organizer.service.IOrganizerWorkerService;

/**
 * 收纳师管理
 */
@RestController
@RequestMapping("/organizer/worker")
public class OrganizerWorkerController extends BaseController
{
    @Autowired
    private IOrganizerWorkerService workerService;

    @PreAuthorize("@ss.hasPermi('organizer:worker:list')")
    @GetMapping("/list")
    public TableDataInfo list(OrganizerWorker worker)
    {
        startPage();
        List<OrganizerWorker> list = workerService.selectOrganizerWorkerList(worker);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('organizer:worker:query')")
    @GetMapping(value = "/{workerId}")
    public AjaxResult getInfo(@PathVariable Long workerId)
    {
        return success(workerService.selectOrganizerWorkerById(workerId));
    }

    @PreAuthorize("@ss.hasPermi('organizer:worker:add')")
    @PostMapping
    public AjaxResult add(@RequestBody OrganizerWorker worker)
    {
        worker.setCreateBy(SecurityUtils.getUsername());
        return toAjax(workerService.insertOrganizerWorker(worker));
    }

    @PreAuthorize("@ss.hasPermi('organizer:worker:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody OrganizerWorker worker)
    {
        worker.setUpdateBy(SecurityUtils.getUsername());
        return toAjax(workerService.updateOrganizerWorker(worker));
    }

    @PreAuthorize("@ss.hasPermi('organizer:worker:audit')")
    @PutMapping("/audit")
    public AjaxResult audit(@RequestBody OrganizerWorker worker)
    {
        worker.setAuditBy(SecurityUtils.getUsername());
        worker.setAuditTime(new Date());
        return toAjax(workerService.updateOrganizerWorkerStatus(worker));
    }

    @PreAuthorize("@ss.hasPermi('organizer:worker:remove')")
    @DeleteMapping("/{workerIds}")
    public AjaxResult remove(@PathVariable Long[] workerIds)
    {
        return toAjax(workerService.deleteOrganizerWorkerByIds(workerIds));
    }
}
