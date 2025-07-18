package com.l1Akr.user.service;

import com.github.pagehelper.PageInfo;
import com.l1Akr.user.pojo.dto.RoleAddDTO;
import com.l1Akr.user.pojo.dto.RoleUpdateDTO;
import com.l1Akr.user.pojo.po.RolePO;

public interface RoleService {
    
    PageInfo<RolePO> getAllRoles(int pageNum, int pageSize);
    
    void addRole(RoleAddDTO roleAddDTO);
    
    void deleteRole(Integer id);
    
    void updateRole(RoleUpdateDTO roleUpdateDTO);
}