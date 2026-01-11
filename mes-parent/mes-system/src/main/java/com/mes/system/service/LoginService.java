package com.mes.system.service;

import com.mes.common.dto.LoginRequest;
import com.mes.common.dto.LoginResponse;

public interface LoginService {
    
    LoginResponse login(LoginRequest loginRequest);
    
    void logout(String token);
}
