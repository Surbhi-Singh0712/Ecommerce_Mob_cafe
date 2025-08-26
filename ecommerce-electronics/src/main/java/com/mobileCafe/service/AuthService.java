package com.mobileCafe.service;

import com.mobileCafe.domain.USER_ROLE;
import com.mobileCafe.request.LoginRequest;
import com.mobileCafe.response.AuthResponse;
import com.mobileCafe.request.SignupRequest;

public interface AuthService {
    void sentLoginOtp(String email, USER_ROLE role) throws Exception;

    String createUser(SignupRequest req) throws Exception;

    AuthResponse signing(LoginRequest req) throws Exception;

}
