package com.bishe.web.controller.organizer;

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
import com.bishe.organizer.domain.OrganizerTraining;
import com.bishe.organizer.service.IOrganizerTrainingService;

/**
 * 培训资料管理
 */
@RestController
@RequestMapping("/organizer/training")
public class OrganizerTrainingController extends BaseController
{
    @Autowired
    private IOrganizerTrainingService trainingService;

    @PreAuthorize("@ss.hasPermi('organizer:training:list')")
    @GetMapping("/list")
    public TableDataInfo list(OrganizerTraining training)
    {
        startPage();
        List<OrganizerTraining> list = trainingService.selectOrganizerTrainingList(training);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('organizer:training:query')")
    @GetMapping(value = "/{trainingId}")
    public AjaxResult getInfo(@PathVariable Long trainingId)
    {
        return success(trainingService.selectOrganizerTrainingById(trainingId));
    }

    @PreAuthorize("@ss.hasPermi('organizer:training:add')")
    @PostMapping
    public AjaxResult add(@RequestBody OrganizerTraining training)
    {
        training.setCreateBy(SecurityUtils.getUsername());
        return toAjax(trainingService.insertOrganizerTraining(training));
    }

    @PreAuthorize("@ss.hasPermi('organizer:training:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody OrganizerTraining training)
    {
        training.setUpdateBy(SecurityUtils.getUsername());
        return toAjax(trainingService.updateOrganizerTraining(training));
    }

    @PreAuthorize("@ss.hasPermi('organizer:training:remove')")
    @DeleteMapping("/{trainingIds}")
    public AjaxResult remove(@PathVariable Long[] trainingIds)
    {
        return toAjax(trainingService.deleteOrganizerTrainingByIds(trainingIds));
    }
}
