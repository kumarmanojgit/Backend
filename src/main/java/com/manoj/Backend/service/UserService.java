package com.manoj.Backend.service;

import com.manoj.Backend.Entity.User;

public interface UserService {
    User UserSignupDetails(User user) throws Exception;
    User UserLoginDetails(String email, String password) throws  Exception;
}
