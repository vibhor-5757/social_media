package com.vibhor.RestApi.RestApi.Controllers;

import com.vibhor.RestApi.RestApi.DTO.RegisterRequest;
import com.vibhor.RestApi.RestApi.Models.User;
import com.vibhor.RestApi.RestApi.Models.UserAuth;
import com.vibhor.RestApi.RestApi.Services.UserAuthService;
import com.vibhor.RestApi.RestApi.Services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {
    private final UserAuthService userAuthService;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserAuthService userAuthService, UserService userService, PasswordEncoder passwordEncoder) {
        this.userAuthService = userAuthService;
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request){
        if (userAuthService.findUserAuthByUsername(request.getUsername()) != null){
            return ResponseEntity.badRequest().body("Username already taken");
        }
        UserAuth userAuth = new UserAuth();
        userAuth.setUsername(request.getUsername());
        userAuth.setPassword(passwordEncoder.encode(request.getPassword()));
        userAuth = userAuthService.save(userAuth);

        User user = new User();
        user.setUserAuth(userAuth);
        user.setName(request.getName());
        user.setBirthDate(request.getBirthDate());
        userService.save(user);

        return ResponseEntity.ok("User registered successfully");

    }
}
