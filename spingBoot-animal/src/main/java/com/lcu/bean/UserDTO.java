package com.lcu.bean;

import lombok.Data;

import java.util.List;

@Data
public class UserDTO extends User{
    private List<Attendance> attendanceList;
}
