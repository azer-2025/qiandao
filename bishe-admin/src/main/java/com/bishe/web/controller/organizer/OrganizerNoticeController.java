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
import com.bishe.organizer.domain.OrganizerNotice;
import com.bishe.organizer.service.IOrganizerNoticeService;

/**
 * 平台公告管理
 */
@RestController
@RequestMapping("/organizer/notice")
public class OrganizerNoticeController extends BaseController
{
    @Autowired
    private IOrganizerNoticeService noticeService;

    @PreAuthorize("@ss.hasPermi('organizer:notice:list')")
    @GetMapping("/list")
    public TableDataInfo list(OrganizerNotice notice)
    {
        startPage();
        List<OrganizerNotice> list = noticeService.selectOrganizerNoticeList(notice);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('organizer:notice:query')")
    @GetMapping(value = "/{noticeId}")
    public AjaxResult getInfo(@PathVariable Long noticeId)
    {
        return success(noticeService.selectOrganizerNoticeById(noticeId));
    }

    @PreAuthorize("@ss.hasPermi('organizer:notice:add')")
    @PostMapping
    public AjaxResult add(@RequestBody OrganizerNotice notice)
    {
        notice.setCreateBy(SecurityUtils.getUsername());
        return toAjax(noticeService.insertOrganizerNotice(notice));
    }

    @PreAuthorize("@ss.hasPermi('organizer:notice:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody OrganizerNotice notice)
    {
        notice.setUpdateBy(SecurityUtils.getUsername());
        return toAjax(noticeService.updateOrganizerNotice(notice));
    }

    @PreAuthorize("@ss.hasPermi('organizer:notice:remove')")
    @DeleteMapping("/{noticeIds}")
    public AjaxResult remove(@PathVariable Long[] noticeIds)
    {
        return toAjax(noticeService.deleteOrganizerNoticeByIds(noticeIds));
    }
}
