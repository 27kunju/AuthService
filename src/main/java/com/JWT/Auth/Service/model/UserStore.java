package com.JWT.Auth.Service.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;


@Component
public class UserStore {

    private static Map<String, String> users = new HashMap<>();

    static{
        users.put("user1", "pass1");
        users.put("user2", "pass2");
        users.put("admin", "admin");
    }

    public boolean checkUserExists(String name, String password){
        return users.containsKey(name) && users.get(name).equals(password);
    }

    public void addUser(String name, String password){

        users.put(name, password);

    }


}
