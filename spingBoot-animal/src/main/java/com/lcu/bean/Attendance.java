package com.lcu.bean;

import lombok.Data;

@Data
public class Attendance {
    private int id;
    private int uid;
    private String time;
    private Integer status;
}
