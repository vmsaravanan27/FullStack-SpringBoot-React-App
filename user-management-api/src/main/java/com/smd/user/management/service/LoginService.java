package com.smd.user.management.service;

import com.smd.user.management.dto.LoginRequest;
import com.smd.user.management.dto.LoginResponse;

public interface LoginService {

    LoginResponse login(LoginRequest request);
}
