package com.example.demo.service;

import com.example.demo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class UserService {

    List<User> users= new ArrayList<>(Arrays.asList(new User(101, "nikhil", "nikhil@gmail.com", 123456),
            new User(102, "Nitish", "nitish@gmail.com", 465132), new User(103, "rishav", "rishav@gmail.com", 779865)));

    public List<User> getUsersService(){
        return users;
    }

    public User getUserServiceId(int id){
        User user=null;
        for(User temp:users){
            if(temp.getId()==id){
                user=temp;
                break;
            }
        }
        return user;
    }

    public String setUserService(User user){
        users.add(user);
        return "User Saved Successfully";
    }

    public String updateUserService(User t){
        for(User u:users){
            if(u.getId()==t.getId()){
                u.setName(t.getName());
            }
        }
        return "user updated successfully";
    }
    public String deleteUser(int id){
        boolean check=false;
        for(User temp:users){
            if(temp.getId()==id){
                users.remove(temp);
                check=true;
                break;
            }
        }
        return check?"Deleted Successfully":"User not found";
    }
}
