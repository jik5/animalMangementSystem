package com.lcu.bean;

import lombok.Data;

import java.util.List;

@Data
public class FeedingDTO {
    private int id;
    private Integer uid;
    private Integer aid;
    private String animalName;
    private String pic;
    private String stadiumName;
    private List<Integer> aidList;
}
