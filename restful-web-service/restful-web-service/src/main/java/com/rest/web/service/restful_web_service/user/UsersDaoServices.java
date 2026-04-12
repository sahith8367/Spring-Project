package com.rest.web.service.restful_web_service.user;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Component
public class UsersDaoServices {
    private static int count=0;
    static List<User> users = new ArrayList<>();
    static {
        users.add(new User(++count,"Sahith", LocalDateTime.now().minusYears(24)));
        users.add(new User(++count,"sharath", LocalDateTime.now().minusYears(41)));
        users.add(new User(++count,"Naveen", LocalDateTime.now().minusYears(18)));
        users.add(new User(++count,"Arjun", LocalDateTime.now().minusYears(21)));
        users.add(new User(++count,"Aravind", LocalDateTime.now().minusYears(43)));
    }
    public List<User> findAll(){
        return users;
    }
    public User findById(int id){
        Predicate<? super User> predicate= user -> user.getId().equals(id);
        return users.stream().filter(predicate).findFirst().orElse(null);
    }
    public User addUser(User user){
        user.setId(++count);
        users.add(user);
        return user;
    }
    public void deleteById(int id){
        Predicate<? super User> predicate =user -> user.getId().equals(id);
        users.removeIf(predicate);
    }

}
