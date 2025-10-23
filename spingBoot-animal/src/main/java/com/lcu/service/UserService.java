package com.lcu.service;

import com.lcu.bean.*;

import java.util.List;

public interface UserService {
    User getUserInfo(String email);

    int attendance(Attendance attendance);

    Attendance getRecordByToday(Integer uid);

    List<Attendance> getAllRecordByUid(Integer uid);

    Page<UserDTO> getAllUserInfo(Integer pageNum, Integer pageSize, User user);

    int addUserInfo(User user);

    int updateUserInfo(User user);

    int deleteUserInfo(Integer id);
}
