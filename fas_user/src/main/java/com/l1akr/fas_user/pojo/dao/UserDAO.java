package com.l1akr.fas_user.pojo.dao;

import com.l1akr.fas_common.pojo.po.UserPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Component;

@Mapper
@Component
public interface UserDAO {

    UserPO getUserByUserPO(UserPO userPO);

    void insertUserByUserPO(UserPO userPO);

    void updateUserByUserPO(@Param("telephone") String telephone,
                            @Param("userPO") UserPO userPO);

    void deleteUserByUserPO(UserPO userPO);
}
