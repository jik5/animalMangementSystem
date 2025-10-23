package com.lcu.service;

import com.lcu.bean.*;

import java.util.List;
import java.util.Map;

public interface AnimalService {
    List<StadiumDTO> queryAllStadiumList();

    List<Type> queryAllAnimalType();

    List<AnimalDTO> queryAllAnimalByType(Integer typeId);

    int addFeedBack(FeedBackDTO feedBackDTO);

    Page<FeedBackDTO> getAllFeedList(Integer pageNum, Integer pageSize);

    List<StadiumEcharts> getAllStadiumEcharts();

    List<StadiumEcharts> getSellCountEcharts();

    Page<AnimalDTO> getAllAnimal(Integer pageNum, Integer pageSize, Animal animal);

    List<Type> getAllAnimalType();

    Page<Standard> getAllRules(Integer pageNum, Integer pageSize, Integer id);

    List<FeedingDTO> getAllAnimalByUid(Integer uid);

    List<FeedingDTO> getAllAnimalByNotUid(Integer uid);
    List<FeedingDTO> getAllAnimals();

    int addMyAnimals(FeedingDTO feedingDTO);

    Map getAiStadiumList(Double money);

    int addAnimal(Animal animal);

    int updateAnimal(Animal animal);

    int deleteAnimal(Integer id);
    int addStandard(Standard standard);
    int updateStandard(Standard standard);
    int deleteStandard(Integer id);
}
