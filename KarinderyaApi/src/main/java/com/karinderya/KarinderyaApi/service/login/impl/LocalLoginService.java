package com.karinderya.KarinderyaApi.service.login.impl;

import com.karinderya.KarinderyaApi.model.entity.Accounts;
import com.karinderya.KarinderyaApi.repository.AccountRepository;
import com.karinderya.KarinderyaApi.service.login.LoginService;
import org.springframework.stereotype.Service;

@Service
public class LocalLoginService implements LoginService {
    private final AccountRepository repository;

    public LocalLoginService(AccountRepository repository){
        this.repository=repository;
    }
    @Override
    public boolean loginUser(String username, String password) {
       return repository.existsByUsernameAndPassword(username,password);
    }

    @Override
    public boolean logoutUser(String username, String password) {
        return true;
    }
}
