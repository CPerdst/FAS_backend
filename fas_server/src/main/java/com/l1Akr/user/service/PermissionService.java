package com.l1Akr.user.service;

import com.github.pagehelper.PageInfo;
import com.l1Akr.user.pojo.dto.PermissionAddDTO;
import com.l1Akr.user.pojo.dto.PermissionUpdateDTO;
import com.l1Akr.user.pojo.po.PermissionPO;

public interface PermissionService {
    
    PageInfo<PermissionPO> getAllPermissions(int pageNum, int pageSize);
    
    void addPermission(PermissionAddDTO permissionAddDTO);
    
    void deletePermission(Integer id);
    
    void updatePermission(PermissionUpdateDTO permissionUpdateDTO);
} 