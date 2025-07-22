package com.l1akr.fas_user.pojo.vo;

import com.l1akr.fas_common.pojo.po.UserPO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新用户实体")
public class UserUpdateVO {

    @Schema(description = "用户号码")
    private String telephone;

    @Schema(description = "用户更新数据")
    private UserToUpdateDataVO userToUpdateDataVO;

}
