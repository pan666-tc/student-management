package com.example.demo.mapper;
import com.example.demo.entity.User;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface UserMapper {
    @Select("select * from user")
    List<User> findall();
    @Insert("insert into user(id,name,age,email) values (#{id},#{name},#{age},#{email})")
    void adduser(User user);
    @Update("update user set name=#{name},age=#{age},email=#{email} where id=#{id}")
    void updatebyid(User user);
    @Delete("delete from user where id=#{id}")
    void deletebyid(int id);
    @Select("select * from user where id=#{id}")
    List<User> finduser(int id);
}
