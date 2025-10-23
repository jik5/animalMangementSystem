package com.lcu.bean;

import lombok.Data;

import java.util.List;

@Data
public class StadiumDTO  extends Stadium{
    private List<StadiumItemDTO> stadiumItems;
}
