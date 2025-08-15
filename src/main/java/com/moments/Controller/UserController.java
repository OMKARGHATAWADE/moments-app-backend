package com.moments.Controller;


import com.moments.Model.UserModel;
import com.moments.Service.UserService;
import com.moments.component.JwtTokenProvider;
import com.moments.dto.LoginRequest;
import com.moments.dto.LoginResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final JwtTokenProvider jwtTokenProvider;


    //constructor injection
    public UserController(UserService userService, JwtTokenProvider jwtTokenProvider) {
        this.userService = userService;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    //register endpoint
    @PostMapping("/register")
    public ResponseEntity<UserModel>registerUser(  @Valid @RequestBody UserModel userModel) {
        UserModel savedUser = userService.registerUser(userModel);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

    @PostMapping("/login")
    public  ResponseEntity<LoginResponse> loginUser(@Valid @RequestBody LoginRequest loginRequest) {
        boolean valid = userService.validateUser(loginRequest.getEmail(), loginRequest.getPassword());
        if(!valid) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);

        }
        String token = jwtTokenProvider.generateToken(loginRequest.getEmail());
        return ResponseEntity.ok(new LoginResponse(token));
    }

}
