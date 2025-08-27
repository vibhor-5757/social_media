package com.vibhor.RestApi.RestApi.Services;

import com.vibhor.RestApi.RestApi.Models.User;
import com.vibhor.RestApi.RestApi.repository.UserRepository;
import jakarta.validation.constraints.Null;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepo;

    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public List<User> getAllUsers(){
        return userRepo.findAll();
    }

    public User findUserById(int id){
        return (User) userRepo.findById(id).orElse(null);
    }

    public User save(User user) {
        return userRepo.save(user);
    }

    public void deleteById(int id) {
        User u = userRepo.findById(id).orElse(null);
        if(u==null){
            System.out.println("User with ID: "+ id +" does not exist");
        }
        else{
            userRepo.delete(u);
        }
    }

    public void updateById(int id, User upadtedUser) {
        User existingUser = userRepo.findById(id).orElse(null);
        if (existingUser!=null){
            existingUser.setName(upadtedUser.getName());
            existingUser.setBirthDate(upadtedUser.getBirthDate());
            existingUser.setPosts(upadtedUser.getPosts());
            userRepo.save(existingUser);
        }
        else{
            System.out.println("User with ID: "+ id +" does not exist");
        }
    }
}
