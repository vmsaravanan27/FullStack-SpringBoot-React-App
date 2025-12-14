package com.smd.user.management.service;

import com.smd.user.management.dto.LoginRequest;
import com.smd.user.management.dto.LoginResponse;
import com.smd.user.management.entity.RoleTbl;
import com.smd.user.management.entity.UserTbl;
import com.smd.user.management.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LoginServiceImpl implements LoginService {

    private final UserRepository userRepository;

    private final JwtTokenService jwtTokenService;

    private final PasswordEncoder passwordEncoder;

    public LoginServiceImpl(UserRepository userRepository, JwtTokenService jwtTokenService, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtTokenService = jwtTokenService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        Optional<UserTbl> userTbl = userRepository.findByEmailId(request.emailId());
        if (userTbl.isEmpty()) {
            // User not found
            throw new RuntimeException("Invalid credentials");
        }
        boolean matches = passwordEncoder.matches(request.passcode(), userTbl.get().getPasscode());
        if (!matches) {
            // Password incorrect
            throw new RuntimeException("Invalid credentials");
        }
        List<String> roles = userTbl.get().getRoles().stream().map(RoleTbl::getRoleName).toList();
        String jwtToken = jwtTokenService.generateToken(userTbl.get().getFirstName(), roles);
        return new LoginResponse(userTbl.get().getFirstName(), roles, jwtToken);
    }
}
