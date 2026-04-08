package com.bishe.web.controller.organizer;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.bishe.common.core.controller.BaseController;
import com.bishe.common.core.domain.AjaxResult;
import com.bishe.common.core.domain.entity.SysUser;
import com.bishe.common.core.page.TableDataInfo;
import com.bishe.system.service.ISysUserService;

/**
 * 平台用户管理
 */
@RestController
@RequestMapping("/organizer/user")
public class OrganizerUserController extends BaseController
{
    @Autowired
    private ISysUserService userService;

    @PreAuthorize("@ss.hasPermi('organizer:user:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysUser user)
    {
        startPage();
        List<SysUser> list = userService.selectUserList(user);
        list = list.stream().filter(item -> item.getUserId() != null && item.getUserId() > 2).collect(Collectors.toList());
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('organizer:user:query')")
    @GetMapping(value = "/{userId}")
    public AjaxResult getInfo(@PathVariable Long userId)
    {
        return success(userService.selectUserById(userId));
    }

    @PreAuthorize("@ss.hasPermi('organizer:user:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody SysUser user)
    {
        return toAjax(userService.updateUser(user));
    }

    @PreAuthorize("@ss.hasPermi('organizer:user:remove')")
    @DeleteMapping("/{userIds}")
    public AjaxResult remove(@PathVariable Long[] userIds)
    {
        int rows = 0;
        for (Long userId : userIds)
        {
            rows += userService.deleteUserById(userId);
        }
        return toAjax(rows);
    }
}
