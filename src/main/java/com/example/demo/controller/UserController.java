package com.example.demo.controller;

import com.example.demo.Result.result;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;

    @GetMapping("/list")
    public result<List<User>> getUserall(){
        List<User> userList=userService.findall();
        return result.success(userList);
    }
    @PostMapping("/add")
    public result<String> addUser(@RequestBody User user){
        userService.adduser(user);
        return result.success("add success");
    }
    @PutMapping("/update")
    public result<String> updateUser(@RequestBody User user){
        userService.updateuser(user);
        return result.success("update success");
    }
    @DeleteMapping("/{id}")
    public result<String> deleteuser(@PathVariable("id") int id){
        userService.deleteuser(id);
        return result.success("delete success");
    }
    @GetMapping("/{id}")
    public result<List<User>> getUser(@PathVariable("id") int id){
        List<User> listuser=userService.findbyid(id);
        if(listuser.isEmpty()){
            return result.error("用户不存在");
        }
        return result.success(listuser);
    }
}
