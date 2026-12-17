package com.karinderya.KarinderyaApi.service.login.impl;

import com.karinderya.KarinderyaApi.exceptions.AccountNotFoundException;
import com.karinderya.KarinderyaApi.model.dto.requests.AccountLoginRequest;
import com.karinderya.KarinderyaApi.model.entity.Accounts;
import com.karinderya.KarinderyaApi.repository.AccountRepository;
import com.karinderya.KarinderyaApi.service.login.LoginService;
import org.springframework.stereotype.Service;

@Service
public class LocalLoginService implements LoginService {
    private final AccountRepository repository;

    public LocalLoginService(AccountRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean loginUser(String username, String password) {
        return repository.existsByUsernameAndPassword(username, password);
    }

    @Override
    public boolean logoutUser(String username, String password) {
        return true;
    }

    @Override
    public boolean createUser(AccountLoginRequest req) {
        Accounts acc = new Accounts(req);
        return repository.save(acc) == acc;
    }

    @Override
    public boolean deleteUser(Long id) {
        Accounts acc = getAccount(id);
        repository.delete(acc);
        return true;
    }

    private Accounts getAccount(Long id) {
        Accounts acc = repository.findById(id).orElseThrow(() -> new AccountNotFoundException("Error finding account"));
        return acc;
    }
}
