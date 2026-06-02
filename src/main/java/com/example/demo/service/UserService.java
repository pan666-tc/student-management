package com.example.demo.service;


import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Resource
    private UserMapper usermapper;

    public List<User> findall(){
        return usermapper.findall();
    }

    public List<User> findbyid(int id){
        return usermapper.finduser(id);
    }

    public void adduser(User user){
        usermapper.adduser(user);
    }

    public void updateuser(User user){
        usermapper.updatebyid(user);
    }

    public void deleteuser(int id){
        usermapper.deletebyid(id);
    }

}
