package com.example.Blogging_platform2.service.inter_face;

import com.example.Blogging_platform2.model.User;

import java.util.List;

public interface UserServices {

    public User registerUser(User user);
    public User findByUsername(String username) ;
    public User findById(Long id) ;
    public List<User> findAll() ;
    public void deleteUser(Long id) ;
}
