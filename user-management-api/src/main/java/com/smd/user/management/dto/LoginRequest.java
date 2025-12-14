package com.smd.user.management.dto;

public record LoginRequest(
        String emailId,
        String passcode
) {
}
