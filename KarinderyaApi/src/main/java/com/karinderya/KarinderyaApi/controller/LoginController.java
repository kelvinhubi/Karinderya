package com.karinderya.KarinderyaApi.controller;

import com.karinderya.KarinderyaApi.model.dto.requests.AccountLoginRequest;
import com.karinderya.KarinderyaApi.model.dto.response.AccountLoginResponse;
import com.karinderya.KarinderyaApi.service.login.LoginService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/login")
public class LoginController {
    private final Logger log = LoggerFactory.getLogger(LoginController.class);
    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping
    public ResponseEntity<AccountLoginResponse> loginUser(@RequestBody AccountLoginRequest acc) {
        log.info("Login request started!!");
        AccountLoginResponse result = new AccountLoginResponse();
        if (loginService != null &&
                loginService.loginUser(acc.getUsername(), acc.getPassword())) {
            result.setAccountStatus(1);
            return new ResponseEntity<>(result, HttpStatus.OK);
        }
        throw new RuntimeException("Error Login");
    }

    @PostMapping("/createUser")
    public ResponseEntity<String> createUser(@RequestBody AccountLoginRequest acc) {
        loginService.createUser(acc);
        return new ResponseEntity<>("Account Created", HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        loginService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
