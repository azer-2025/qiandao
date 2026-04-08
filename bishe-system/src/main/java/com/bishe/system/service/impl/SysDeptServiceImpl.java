package com.bishe.system.service.impl;

import java.util.Collections;
import java.util.List;
import org.springframework.stereotype.Service;
import com.bishe.common.constant.UserConstants;
import com.bishe.common.core.domain.TreeSelect;
import com.bishe.common.core.domain.entity.SysDept;
import com.bishe.system.service.ISysDeptService;

/**
 * 部门管理 服务实现
 *
 *
 */
@Service
public class SysDeptServiceImpl implements ISysDeptService
{
    @Override
    public List<SysDept> selectDeptList(SysDept dept)
    {
        return Collections.emptyList();
    }

    @Override
    public List<TreeSelect> selectDeptTreeList(SysDept dept)
    {
        return Collections.emptyList();
    }

    @Override
    public List<SysDept> buildDeptTree(List<SysDept> depts)
    {
        return Collections.emptyList();
    }

    @Override
    public List<TreeSelect> buildDeptTreeSelect(List<SysDept> depts)
    {
        return Collections.emptyList();
    }

    @Override
    public List<Long> selectDeptListByRoleId(Long roleId)
    {
        return Collections.emptyList();
    }

    @Override
    public SysDept selectDeptById(Long deptId)
    {
        return null;
    }

    @Override
    public int selectNormalChildrenDeptById(Long deptId)
    {
        return 0;
    }

    @Override
    public boolean hasChildByDeptId(Long deptId)
    {
        return false;
    }

    @Override
    public boolean checkDeptExistUser(Long deptId)
    {
        return false;
    }

    @Override
    public boolean checkDeptNameUnique(SysDept dept)
    {
        return UserConstants.UNIQUE;
    }

    @Override
    public void checkDeptDataScope(Long deptId)
    {
    }

    @Override
    public int insertDept(SysDept dept)
    {
        return 0;
    }

    @Override
    public int updateDept(SysDept dept)
    {
        return 0;
    }

    public void updateDeptChildren(Long deptId, String newAncestors, String oldAncestors)
    {
    }

    @Override
    public int deleteDeptById(Long deptId)
    {
        return 0;
    }
}
