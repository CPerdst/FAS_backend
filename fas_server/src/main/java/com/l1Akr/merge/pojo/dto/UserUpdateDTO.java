package com.l1Akr.merge.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserUpdateDTO {
    String username;
    String oldPassword;
    String newPassword;
    String telephone;
    Boolean sex;
    Boolean deletable = true;
}
