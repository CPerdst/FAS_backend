package com.l1Akr.merge.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PermissionUpdateDTO {

    private Integer id;
    
    private String permissionName;

    private String permissionDesc;
    
    private Boolean deletable = true;
} 