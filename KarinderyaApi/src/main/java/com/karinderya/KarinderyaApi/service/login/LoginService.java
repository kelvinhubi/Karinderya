package com.karinderya.KarinderyaApi.service.login;

public interface LoginService {

    boolean loginUser(String username, String password);
    boolean logoutUser(String username, String password);
}
