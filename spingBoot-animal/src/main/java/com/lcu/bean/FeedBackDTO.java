package com.lcu.bean;

import lombok.Data;

import java.util.List;

@Data
public class FeedBackDTO extends FeedBack{
    private List<String> feedBackPics;
    private String username;
    private String pic;
}
