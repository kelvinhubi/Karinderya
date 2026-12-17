package com.karinderya.KarinderyaApi.service.login;

import com.karinderya.KarinderyaApi.model.dto.requests.AccountLoginRequest;

public interface LoginService {

    boolean loginUser(String username, String password);

    boolean logoutUser(String username, String password);

    boolean createUser(AccountLoginRequest req);

    boolean deleteUser(Long id);
}
