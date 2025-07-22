package com.l1akr.fas_user.service;

import com.l1akr.fas_common.pojo.po.UserPO;
import com.l1akr.fas_common.pojo.vo.UserAddVO;
import com.l1akr.fas_common.util.SHAUtil;
import com.l1akr.fas_user.pojo.dao.UserDAO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
@Slf4j
public class UserService {

    private final UserDAO userDAO;

    private final SHAUtil shaUtil = new SHAUtil();

    public UserService(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    public UserPO getUserInfo(UserPO userPO) {
        return userDAO.getUserByUserPO(userPO);
    }

    public void addUser(UserAddVO userAddVO) {
        String telephone = userAddVO.telephone;
        UserPO queryByTelephone = new UserPO();
        queryByTelephone.setTelephone(telephone);
        UserPO queryResult = userDAO.getUserByUserPO(queryByTelephone);

        if (queryResult != null) {
            throw new RuntimeException("该手机已经被注册");
        }

        UserPO userPO = new UserPO();
        BeanUtils.copyProperties(userAddVO, userPO);
        userPO.setPassword(shaUtil.SHA256(userAddVO.password));
        userPO.initTime();

        userDAO.insertUserByUserPO(userPO);
    }

    public void updateUser(String telephone, UserPO userPO) {
        UserPO queryUserPO = new UserPO();
        queryUserPO.setTelephone(telephone);
        UserPO resultUserPO = userDAO.getUserByUserPO(queryUserPO);
        if (resultUserPO == null) {
            String eMsg = "手机号码" + telephone + " 未注册";
            throw new RuntimeException(eMsg);
        }
        UserPO updateUserPO = new UserPO();
        updateUserPO.setUsername(userPO.getUsername());
        updateUserPO.setPassword(shaUtil.SHA256(userPO.getPassword()));
        updateUserPO.setSex(userPO.getSex());

        userDAO.updateUserByUserPO(telephone, updateUserPO);
    }

    public void deleteUser(UserPO userPO) {
        if (getUserInfo(userPO) == null) {
            throw new RuntimeException(String.format("未找到手机号码为%s的用户", userPO.getTelephone()));
        }
        userDAO.deleteUserByUserPO(userPO);
    }

}
