package com.JWT.Auth.Service.Controllers;

import com.JWT.Auth.Service.Dtos.AuthRequestDto;
import com.JWT.Auth.Service.Services.JwtService;
import com.JWT.Auth.Service.model.UserStore;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class authController {

    private final UserStore userStore;

    private final JwtService jwtService;

    authController(UserStore userStore, JwtService jwtService){
        this.userStore = userStore;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public String register(@RequestBody AuthRequestDto authRequestDto){

        userStore.addUser(authRequestDto.getName(), authRequestDto.getPassword());
        return "User registered successfully";
    }

    @PostMapping("/login")
    public String login(@RequestBody AuthRequestDto authRequestDto){

        String name = authRequestDto.getName();
        String password = authRequestDto.getPassword();
        if(userStore.checkUserExists(name, password)){
            return jwtService.generateToken(name);
        }

        throw new RuntimeException("Invalid exception");
    }

    @GetMapping("/welcome")
    public String welcome(){
        return "Welcome";
    }
}
