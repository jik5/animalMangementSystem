package com.lcu.controller;

import ch.qos.logback.core.util.StringUtil;
import com.google.code.kaptcha.Producer;
import com.lcu.bean.*;
import com.lcu.service.UserService;
import com.lcu.utils.EmailUtil;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
//处理跨域的注解
@CrossOrigin
@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    UserService userService;

    /* redis模版引擎 */
    @Autowired
    StringRedisTemplate redisTemplate;

    /* 谷歌验证码模版 */
    @Autowired
    Producer producer;

    /* 邮件发送工具类 */
    @Resource
    EmailUtil emailUtil;

    /* 发送验证码的接口 */
    @GetMapping("/getCode")
    public JsonResponse getCode(String email){
        //获取验证码内容
        String text = producer.createText();
        //将验证码内容存储到redis缓存数据库中
        // 为了下次能够对比用户输入的验证码时是否正确
        //2131ADASda-asdas2123-aDs
        String end = UUID.randomUUID().toString().replaceAll("-", "");
        String key = "code:"+ end;
        redisTemplate.opsForValue().set(key,text);

        //将验证那发送给指定邮箱用户
        emailUtil.sendMessageToEmail(text,email);

        return Result.success(key);
    }
    /* 登录接口 */
    @GetMapping("/login")
    public JsonResponse login(String redisKey,String code,String email){
        //根据key值取出缓存中的验证码
        if(StringUtil.isNullOrEmpty(redisKey)){
            return Result.error(Result.LOGIN_ERROR.code,Result.LOGIN_ERROR.msg, "请先点击获取验证再重试！");
        }
        String oldCode = redisTemplate.opsForValue().get(redisKey);
        //判断两个验证码是否一致
        if(!oldCode.equals(code)){
            return Result.error(Result.LOGIN_ERROR.code,Result.LOGIN_ERROR.msg, "验证码错误");
        }
        //拿着邮箱账号查询用户信息
        User user =  userService.getUserInfo(email);
        //密码置空
        user.setPassword(null);
        return Result.success(user);
    }

    @PostMapping("/attendance")
    public JsonResponse attendance(@RequestBody Attendance attendance){
       int i =  userService.attendance(attendance);
       if(i > 0) return Result.success();
       return Result.error();
    }
    /* 查询今天是否已打卡 */
    @GetMapping("/getRecordByToday")
    public JsonResponse getRecordByToday(Integer uid){
       Attendance attendance =  userService.getRecordByToday(uid);
       if(attendance != null) return Result.success(attendance);
       return Result.error();
    }
    /* 获取当前登录人的所有打卡记录 */
    @GetMapping("/getAllRecordByUid")
    public JsonResponse getAllRecordByUid(Integer uid){
       return Result.success(userService.getAllRecordByUid(uid));
    }


    /* 查询所有人员信息 */
    @GetMapping("/getAllUserInfo")
    public JsonResponse getAllUserInfo(@RequestParam(required = false,defaultValue = "1")Integer pageNum,
                                       @RequestParam(required = false,defaultValue = "6")Integer pageSize,User user){
        Page<UserDTO> userDTOPage = userService.getAllUserInfo(pageNum,pageSize,user);
        return Result.success(userDTOPage);
    }

    /* 添加用户 */
    @PostMapping("/addUserInfo")
    public JsonResponse addUserInfo(@RequestBody User user){
        int i = userService.addUserInfo(user);
        if(i > 0) return Result.success();
        return Result.error();
    }
    /* 修改用户 */
    @PostMapping("/updateUserInfo")
    public JsonResponse updateUserInfo(@RequestBody User user){
        int i = userService.updateUserInfo(user);
        if(i > 0) return Result.success();
        return Result.error();
    }
    @DeleteMapping("/delete/{id}")
    public JsonResponse deleteUser(@PathVariable Integer id) {
        int i = userService.deleteUserInfo(id);
        if (i > 0) return Result.success();
        return Result.error();
    }
}