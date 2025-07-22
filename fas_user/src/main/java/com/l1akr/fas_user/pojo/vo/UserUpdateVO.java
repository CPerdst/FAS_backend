package com.l1akr.fas_user.pojo.vo;

import com.l1akr.fas_common.pojo.po.UserPO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "更新用户实体")
public class UserUpdateVO {

    @Schema(description = "用户号码")
    private String telephone;

    @Schema(description = "用户更新数据")
    private UserPO userPO;

}
