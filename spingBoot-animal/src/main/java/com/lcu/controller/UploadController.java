package com.lcu.controller;


import cn.hutool.core.io.file.FileNameUtil;
import com.lcu.bean.JsonResponse;
import com.lcu.bean.Result;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@RestController
@RequestMapping("/upload")
public class UploadController {
    @Value("${file.imgMapping}")
    private String imageMapping;

    @Value("${file.imgLocation}")
    private String trendsLocation;

    @PostMapping("/uploadImg")
    public JsonResponse uploadImg(MultipartFile file, String type){
        String originalFilename = file.getOriginalFilename();
        String end = FileNameUtil.getSuffix(originalFilename);
        String prefix = UUID.randomUUID().toString().replaceAll("-", "");
        String newName = prefix + "." + end;

        String mappingUrl = "";
        if("feedback".equals(type)){
            mappingUrl = "feedback/";
        }else if("user".equals(type)){
            mappingUrl = "user/";
        }else if("animal".equals(type)){
            mappingUrl = "animals/";
        }
        File ff = new File(trendsLocation+mappingUrl,newName);
        try {
            file.transferTo(ff);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return Result.success(imageMapping + mappingUrl + newName);
    }
}
