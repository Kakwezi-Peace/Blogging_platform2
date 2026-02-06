package com.example.Blogging_platform2.service.prod;

import com.example.Blogging_platform2.model.User;
import com.example.Blogging_platform2.repository.UserRepository;
import com.example.Blogging_platform2.service.inter_face.UserServices;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Profile("com/example/Blogging_platform2/service/prod")
public class UserProdService implements UserServices {
    private final UserRepository userRepository;

    public UserProdService(UserRepository userRepository) {

        this.userRepository = userRepository;
    }

    @Override
    public User registerUser(User user) {
        userRepository.save(user);
        return userRepository.findByUsername(user.getUsername());
    }

    @Override
    public User findByUsername(String username) {

        return userRepository.findByUsername(username);
    }

    @Override
    public User findById(Long id) {

        return userRepository.findById(id);
    }

    @Override
    public List<User> findAll() {

        return userRepository.findAll();
    }

    @Override
    public void deleteUser(Long id) {

        userRepository.deleteById(id);
    }
}
