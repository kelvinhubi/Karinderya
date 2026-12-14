package com.karinderya.KarinderyaApi.controller;

import com.karinderya.KarinderyaApi.model.dto.AccountLoginRequest;
import com.karinderya.KarinderyaApi.model.dto.AccountLoginResponse;
import com.karinderya.KarinderyaApi.service.login.LoginService;
import org.springframework.boot.logging.LoggingInitializationContext;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/login")
public class LoginController {

    private final LoginService loginService;
    public LoginController(LoginService loginService){
        this.loginService=loginService;
    }
    @PostMapping
    public ResponseEntity<AccountLoginResponse> loginUser(@RequestBody AccountLoginRequest acc){
        AccountLoginResponse result = new AccountLoginResponse();
        if(loginService != null &&
                loginService.loginUser(acc.getUsername(), acc.getPassword())
        ){
            result.setAccountStatus(1);
            return new ResponseEntity<>(result, HttpStatus.OK);
        }
        throw new RuntimeException("Error Login");
    }
}
