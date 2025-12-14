package com.smd.user.management.api;
// HelloController.java
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/me")
    public String me(@AuthenticationPrincipal Jwt jwt) {
        return "Hello " + jwt.getSubject() + " with roles " + jwt.getClaim("roles");
    }

    @GetMapping("/admin/only")
    public String adminOnly() {
        return "Secret admin data";
    }
}
