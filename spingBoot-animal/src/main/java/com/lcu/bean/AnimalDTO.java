package com.lcu.bean;

import lombok.Data;

@Data
public class AnimalDTO  extends Animal{
    private String foodName;
    private int status;
    private String stadiumName;
    private String typeName;
}
