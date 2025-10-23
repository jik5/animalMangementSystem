package com.lcu.mapper;

import com.lcu.bean.Attendance;
import com.lcu.bean.User;
import com.lcu.bean.UserDTO;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface UserMapper {
    User getUserInfo(String email);

    int attendance(Attendance attendance);

    Attendance getRecordByToday(Integer uid);

    List<Attendance> getAllRecordByUid(Integer uid);

    List<UserDTO> getAllUserInfo(User user);

    int addUserInfo(User user);

    int updateUserInfo(User user);

    int deleteUserInfo(Integer id);
}
