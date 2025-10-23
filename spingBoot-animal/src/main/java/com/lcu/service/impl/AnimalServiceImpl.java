package com.lcu.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.lcu.bean.*;
import com.lcu.mapper.AnimalMapper;
import com.lcu.service.AnimalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AnimalServiceImpl implements AnimalService {
    @Autowired
    AnimalMapper animalMapper;

    @Override
    public List<StadiumDTO> queryAllStadiumList() {

        return animalMapper.queryAllStadiumList();
    }

    @Override
    public List<Type> queryAllAnimalType() {
        return animalMapper.queryAllAnimalType();
    }

    @Override
    public List<AnimalDTO> queryAllAnimalByType(Integer typeId) {
        return animalMapper.queryAllAnimalByType(typeId);
    }
    @Transactional
    @Override
    public int addFeedBack(FeedBackDTO feedBackDTO) {
        int i =  animalMapper.addFeedBack(feedBackDTO);
        int z =  animalMapper.addPics(feedBackDTO.getFeedBackPics(),feedBackDTO.getId());
        return i + z;
    }

    @Override
    public Page<FeedBackDTO> getAllFeedList(Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum,pageSize);
        List<FeedBackDTO> feedBackDTOS = animalMapper.getAllFeedList();
        PageInfo<FeedBackDTO> pageInfo = new PageInfo<>(feedBackDTOS);

        return new Page<>(pageInfo.getPageNum(),pageInfo.getPageSize(),pageInfo.getList(),pageInfo.getTotal());
    }

    @Override
    public List<StadiumEcharts> getAllStadiumEcharts() {
        return animalMapper.getAllStadiumEcharts();
    }

    @Override
    public List<StadiumEcharts> getSellCountEcharts() {
        return animalMapper.getSellCountEcharts();
    }

    @Override
    public Page<AnimalDTO> getAllAnimal(Integer pageNum, Integer pageSize, Animal animal) {
        PageHelper.startPage(pageNum,pageSize);
        List<AnimalDTO> animalDTOS = animalMapper.getAllAnimal(animal);
        PageInfo<AnimalDTO> pageInfo = new PageInfo<>(animalDTOS);

        return new Page<>(pageInfo.getPageNum(),pageInfo.getPageSize(),pageInfo.getList(),pageInfo.getTotal());
    }

    @Override
    public List<Type> getAllAnimalType() {
        return animalMapper.getAllAnimalType();
    }

    @Override
    public Page<Standard> getAllRules(Integer pageNum, Integer pageSize, Integer id) {
        PageHelper.startPage(pageNum,pageSize);
        List<Standard> animalDTOS = animalMapper.getAllRules(id);
        PageInfo<Standard> pageInfo = new PageInfo<>(animalDTOS);

        return new Page<>(pageInfo.getPageNum(),pageInfo.getPageSize(),pageInfo.getList(),pageInfo.getTotal());

    }

    @Override
    public List<FeedingDTO> getAllAnimalByUid(Integer uid) {
        return animalMapper.getAllAnimalByUid(uid);
    }

    @Override
    public List<FeedingDTO> getAllAnimalByNotUid(Integer uid) {
        return animalMapper.getAllAnimalByNotUid(uid);
    }

    @Override
    public List<FeedingDTO> getAllAnimals() {
        return animalMapper.getAllAnimals();
    }

    @Transactional
    @Override
    public int addMyAnimals(FeedingDTO feedingDTO) {
        try {
            // 1. 先删除该员工的所有动物
            int deletedCount = animalMapper.deleteAnimalsByUid(feedingDTO.getUid());
            System.out.println("删除员工 " + feedingDTO.getUid() + " 的动物数量: " + deletedCount);

            // 2. 如果新动物列表不为空，则添加新动物
            if (feedingDTO.getAidList() != null && !feedingDTO.getAidList().isEmpty()) {
                // 去重处理
                List<Integer> uniqueAidList = feedingDTO.getAidList().stream()
                        .distinct()
                        .collect(Collectors.toList());

                // 创建新的DTO用于插入
                FeedingDTO uniqueFeedingDTO = new FeedingDTO();
                uniqueFeedingDTO.setUid(feedingDTO.getUid());
                uniqueFeedingDTO.setAidList(uniqueAidList);

                int addedCount = animalMapper.addMyAnimals(uniqueFeedingDTO);
                System.out.println("为员工 " + feedingDTO.getUid() + " 添加动物数量: " + addedCount);
                return addedCount;
            }
            return 0;
        } catch (Exception e) {
            System.err.println("分配动物失败: " + e.getMessage());
            throw new RuntimeException("分配动物失败: " + e.getMessage());
        }
    }

    @Override
    public Map getAiStadiumList(Double money) {
        Map map = new HashMap();
        List<Stadium> stadiums = new ArrayList<>();
        List<StadiumDTO> stadiumDTOS = queryAllStadiumList();
        for(Stadium x : stadiumDTOS){
            if(money-x.getPrice() > 0){
                money -= x.getPrice();
                stadiums.add(x);
            }else if(x.getPrice() - money <= 20.0){
                money = 0.0;
                stadiums.add(x);
            }
        }
        if(money != 0.0){
            map.put("money",money);
        }else {
            map.put("money",0.0);
        }
        map.put("stadiumList",stadiums);
        return map;
    }
    // 修改 addAnimal 方法
    @Override
    @Transactional
    public int addAnimal(Animal animal) {
        // 1. 插入动物主表
        int result = animalMapper.insertAnimal(animal);

        // 2. 如果插入成功且分配了场馆，则插入场馆-动物关联
        if (result > 0 && animal.getStadiumId() != null) {
            try {
                // 获取新插入动物的ID（假设使用了selectKey返回主键）
                // 如果animal.getId()在insertAnimal后已经包含了新生成的主键
                animalMapper.insertStadiumItem(animal.getStadiumId(), animal.getId());
                System.out.println("成功添加场馆-动物关联: 场馆ID=" + animal.getStadiumId() + ", 动物ID=" + animal.getId());
            } catch (Exception e) {
                System.err.println("添加场馆-动物关联失败: " + e.getMessage());
                throw new RuntimeException("添加场馆-动物关联失败", e);
            }
        }
        return result;
    }

    // 修改 updateAnimal 方法
    @Override
    @Transactional
    public int updateAnimal(Animal animal) {
        // 1. 更新动物信息
        int result = animalMapper.updateAnimal(animal);

        // 2. 更新场馆关联
        if (result > 0 && animal.getStadiumId() != null) {
            try {
                // 先删除原有的关联
                animalMapper.deleteStadiumItemByAnimalId(animal.getId());
                // 再插入新的关联
                animalMapper.insertStadiumItem(animal.getStadiumId(), animal.getId());
                System.out.println("成功更新场馆-动物关联: 场馆ID=" + animal.getStadiumId() + ", 动物ID=" + animal.getId());
            } catch (Exception e) {
                System.err.println("更新场馆-动物关联失败: " + e.getMessage());
                throw new RuntimeException("更新场馆-动物关联失败", e);
            }
        }
        return result;
    }

    // 修改 deleteAnimal 方法
    @Override
    @Transactional
    public int deleteAnimal(Integer id) {
        // 先删除场馆关联
        animalMapper.deleteStadiumItemByAnimalId(id);
        // 再删除动物
        return animalMapper.deleteAnimal(id);
    }

//    @Override
//    public int addAnimal(Animal animal) {
//        return animalMapper.insertAnimal(animal);
//    }
//
//    @Override
//    public int updateAnimal(Animal animal) {
//        return animalMapper.updateAnimal(animal);
//    }
//
//    @Override
//    public int deleteAnimal(Integer id) {
//        return animalMapper.deleteAnimal(id);
//    }
    @Override
    public int addStandard(Standard standard) {
        return animalMapper.insertStandard(standard);
    }

    @Override
    public int updateStandard(Standard standard) {
        return animalMapper.updateStandard(standard);
    }

    @Override
    public int deleteStandard(Integer id) {
        return animalMapper.deleteStandard(id);
    }
}
