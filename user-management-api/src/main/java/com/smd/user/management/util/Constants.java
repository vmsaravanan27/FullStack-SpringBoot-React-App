package com.smd.user.management.util;

public class Constants {
    private Constants() {
        // private constructor
    }
    //************** JWT *************
    public static final String ALGORITHM = "HmacSHA256";
    public static final String SECRET_KEY = "User Management API = a-very-long-random-secret-change-me";
    public static final String ISSUER = "smd-user-management-api";
    public static final String CLAIM_ROLE = "roles";
}
