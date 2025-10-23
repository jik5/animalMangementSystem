package com.lcu.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.lcu.bean.*;
import com.lcu.mapper.AnimalMapper;
import com.lcu.mapper.UserMapper;
import com.lcu.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    UserMapper userMapper;

    @Override
    public User getUserInfo(String email) {
        return userMapper.getUserInfo(email);
    }

    @Override
    public int attendance(Attendance attendance) {
        return userMapper.attendance(attendance);
    }

    @Override
    public Attendance getRecordByToday(Integer uid) {
        return userMapper.getRecordByToday(uid);
    }

    @Override
    public List<Attendance> getAllRecordByUid(Integer uid) {
        List<Attendance> allRecordByUid = userMapper.getAllRecordByUid(uid);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        allRecordByUid.forEach(x->{
            try {
                Date parse = sdf.parse(x.getTime());
                x.setTime(sdf.format(parse));
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }

        });
        return allRecordByUid;
    }

    @Override
    public Page<UserDTO> getAllUserInfo(Integer pageNum, Integer pageSize, User user) {
        PageHelper.startPage(pageNum,pageSize);
        List<UserDTO> animalDTOS = userMapper.getAllUserInfo(user);
        PageInfo<UserDTO> pageInfo = new PageInfo<>(animalDTOS);

        return new Page<>(pageInfo.getPageNum(),pageInfo.getPageSize(),pageInfo.getList(),pageInfo.getTotal());
    }

    @Override
    public int addUserInfo(User user) {
        return userMapper.addUserInfo(user);
    }

    @Override
    public int updateUserInfo(User user) {
        return userMapper.updateUserInfo(user);
    }

    @Override
    public int deleteUserInfo(Integer id) {
        return userMapper.deleteUserInfo(id);
    }

}
