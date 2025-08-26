package com.mobileCafe.service;

import com.mobileCafe.model.User;

import org.springframework.stereotype.Service;

@Service

public interface UserService  {



     User findUserByEmail(String email) throws Exception;

    User findUserByJwtToken(String jwt)throws Exception;
}
