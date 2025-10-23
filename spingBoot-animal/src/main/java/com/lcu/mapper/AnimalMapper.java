package com.lcu.mapper;

import com.lcu.bean.*;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface AnimalMapper {
    List<StadiumDTO> queryAllStadiumList();


    List<Type> queryAllAnimalType();

    List<AnimalDTO> queryAllAnimalByType(Integer typeId);

    int addFeedBack(FeedBackDTO feedBackDTO);

    int addPics(@Param("list") List<String> feedBackPics, @Param("fid") int fid);

    List<FeedBackDTO> getAllFeedList();

    List<StadiumEcharts> getAllStadiumEcharts();

    List<StadiumEcharts> getSellCountEcharts();

    List<AnimalDTO> getAllAnimal(Animal animal);

    List<Type> getAllAnimalType();

    List<Standard> getAllRules(Integer id);

    List<FeedingDTO> getAllAnimalByUid(Integer uid);

    List<FeedingDTO> getAllAnimalByNotUid(Integer uid);

    int addMyAnimals(FeedingDTO feedingDTO);

    int delOtherAnimals(FeedingDTO feedingDTO);
    List<FeedingDTO> getAllAnimals();

    int deleteAnimalsByUid(Integer uid);

    int insertAnimal(Animal animal);

    int updateAnimal(Animal animal);

    int deleteAnimal(@Param("id")Integer id);
    int insertStandard(Standard standard);
    int updateStandard(Standard standard);
    int deleteStandard(@Param("id") Integer id);

    int insertStadiumItem(@Param("stadiumId") Integer stadiumId, @Param("animalId") Integer animalId);

    int deleteStadiumItemByAnimalId(Integer animalId);

    int getAnimalCountByStadiumId(Integer stadiumId);

}
