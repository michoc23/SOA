package com.market.market.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.market.market.Entity.User;
import com.market.market.Repository.UserRepository;

@Service
public class UserService {
   @Autowired
   UserRepository userRepository;
   public List<User> getAll(){
       return userRepository.findAll();
   }
   public void registerUser(User user){
       userRepository.save(user);
   }
    


}
