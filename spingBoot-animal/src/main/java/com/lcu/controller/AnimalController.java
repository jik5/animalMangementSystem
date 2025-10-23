package com.lcu.controller;

import com.lcu.bean.*;
import com.lcu.service.AnimalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/animal")
public class AnimalController {
    @Autowired
    AnimalService animalService;

    /** 获取所有场馆信息 */
    @GetMapping("/queryAllStadiumList")
    public JsonResponse queryAllStadiumList(){
       List<StadiumDTO> stadiumDtoList =  animalService.queryAllStadiumList();
       return Result.success(stadiumDtoList);
    }
    /** 获取所有动物类别信息 */
    @GetMapping("/queryAllAnimalType")
    public JsonResponse queryAllAnimalType(){
        List<Type> types =  animalService.queryAllAnimalType();
        return Result.success(types);
    }
    /** 根据类别获取所有动物信息 */
    @GetMapping("/queryAllAnimalByType")
    public JsonResponse queryAllAnimalByType(Integer typeId){
        List<AnimalDTO> animalDTOS =  animalService.queryAllAnimalByType(typeId);
        return Result.success(animalDTOS);
    }

    /** 添加反馈信息 */
    @PostMapping("/addFeedBack")
    public JsonResponse addFeedBack(@RequestBody FeedBackDTO feedBackDTO){
        int i =   animalService.addFeedBack(feedBackDTO);
        if(i > 0) return Result.success();
        return Result.error();
    }
    /** 获取所有反馈记录*/
    @GetMapping("/getAllFeedList")
    public JsonResponse getAllFeedList(@RequestParam(required = false,defaultValue = "1")Integer pageNum,
                                       @RequestParam(required = false,defaultValue = "10")Integer pageSize){
        Page<FeedBackDTO> feedBackDTOPage = animalService.getAllFeedList(pageNum,pageSize);
        return Result.success(feedBackDTOPage);
    }

    /* 统计每个场馆的动物数量 */
    @GetMapping("/getAllStadiumEcharts")
    public JsonResponse getAllStadiumEcharts (){
        return Result.success(animalService.getAllStadiumEcharts());
    }

    /* 统计每个场馆的售票数*/
    @GetMapping("/getSellCountEcharts")
    public JsonResponse getSellCountEcharts (){
        return Result.success(animalService.getSellCountEcharts());
    }

    /** 查询所有的动物信息*/
    @GetMapping("/getAllAnimal")
    public JsonResponse  getAllAnimal(@RequestParam(required = false,defaultValue = "1")Integer pageNum,
                                       @RequestParam(required = false,defaultValue = "10")Integer pageSize,Animal animal){
        Page<AnimalDTO> allAnimal = animalService.getAllAnimal(pageNum,pageSize,animal);
        return Result.success(allAnimal);
    }
    /* 查询所有动物类型 */
    @GetMapping("/getAllAnimalType")
    public JsonResponse getAllAnimalType(){
        return Result.success(animalService.getAllAnimalType());
    }

    /* 查询饲养规范 */
    @GetMapping("/getAllRules")
    public JsonResponse getAllRules(@RequestParam(required = false,defaultValue = "1")Integer pageNum,
                                    @RequestParam(required = false,defaultValue = "10")Integer pageSize,Integer  id){
        Page<Standard> allAnimal = animalService.getAllRules(pageNum,pageSize,id);
        return Result.success(allAnimal);
    }
    /* 查询用户所属动物列表 */
    @GetMapping("/getAllAnimalByUid")
    public JsonResponse getAllAnimalByUid(Integer uid){
        return Result.success(animalService.getAllAnimalByUid(uid));
    }
    @GetMapping("/getAllAnimalByNotUid")
    public JsonResponse getAllAnimalByNotUid(Integer uid){
        return Result.success(animalService.getAllAnimalByNotUid(uid));
    }
    @GetMapping("/getAllAnimals")
    public JsonResponse getAllAnimals(){
        return Result.success(animalService.getAllAnimals());
    }
    /* 新增我的动物 */
    @PostMapping("/addMyAnimals")
    public JsonResponse addMyAnimals(@RequestBody FeedingDTO feedingDTO){
        return Result.success(animalService.addMyAnimals(feedingDTO));
    }
    /* 智能推荐可前往的场地 */
    @GetMapping("/getAiStadiumList")
    public JsonResponse getAiStadiumList(Double money){
        return Result.success(animalService.getAiStadiumList(money)) ;
    }
    /* 新增动物 */
    @PostMapping("/addAnimal")
    public JsonResponse addAnimal(@RequestBody Animal animal){
        int result = animalService.addAnimal(animal);
        if(result > 0){
            return Result.success();
        }else{
            return Result.error();
        }
    }

    /* 修改动物信息 */
    @PostMapping("/updateAnimal")
    public JsonResponse updateAnimal(@RequestBody Animal animal){
        int result = animalService.updateAnimal(animal);
        if(result > 0){
            return Result.success();
        }else{
            return Result.error();
        }
    }

    /* 删除动物 */
    @PostMapping("/deleteAnimal/{id}")
    public JsonResponse deleteAnimal(@PathVariable Integer id){
        int result = animalService.deleteAnimal(id);
        if(result > 0){
            return Result.success();
        }else{
            return Result.error();
        }
    }
    /* 新增饲养规范 */
    @PostMapping("/addStandard")
    public JsonResponse addStandard(@RequestBody Standard standard){
        int result = animalService.addStandard(standard);
        if(result > 0){
            return Result.success();
        }else{
            return Result.error();
        }
    }

    /* 修改饲养规范 */
    @PostMapping("/updateStandard")
    public JsonResponse updateStandard(@RequestBody Standard standard){
        int result = animalService.updateStandard(standard);
        if(result > 0){
            return Result.success();
        }else{
            return Result.error();
        }
    }

    /* 删除饲养规范 */
    @PostMapping("/deleteStandard/{id}")
    public JsonResponse deleteStandard(@PathVariable Integer id){
        int result = animalService.deleteStandard(id);
        if(result > 0){
            return Result.success();
        }else{
            return Result.error();
        }
    }
}
