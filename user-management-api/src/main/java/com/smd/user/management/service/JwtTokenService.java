package com.smd.user.management.service;

import java.util.List;

public interface JwtTokenService {

    String generateToken(String username, List<String> roles);
}
