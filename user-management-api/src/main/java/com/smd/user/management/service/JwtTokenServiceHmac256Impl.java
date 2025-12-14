package com.smd.user.management.service;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.JWSSigner;
import com.nimbusds.jose.KeyLengthException;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import com.smd.user.management.util.Constants;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Date;
import java.util.List;

import static com.smd.user.management.util.Constants.CLAIM_ROLE;
import static com.smd.user.management.util.Constants.ISSUER;

@Service
public class JwtTokenServiceHmac256Impl implements JwtTokenService {

    @Override
    public String generateToken(String username, List<String> roles) {
        Instant now = Instant.now();

        // Build claims
        JWTClaimsSet claims = new JWTClaimsSet.Builder()
                .subject(username)
                .issuer(ISSUER)
                .claim(CLAIM_ROLE, roles)
                .expirationTime(Date.from(now.plusSeconds(3600))) // 1 hour
                .issueTime(new Date())
                .build();

        // Sign with HMAC
        JWSSigner signer = null;
        try {
            signer = new MACSigner(Constants.SECRET_KEY.getBytes());
        } catch (KeyLengthException e) {
            throw new RuntimeException(e);
        }

        SignedJWT signedJWT = new SignedJWT(new JWSHeader(JWSAlgorithm.HS256), claims);
        try {
            signedJWT.sign(signer);
        } catch (JOSEException e) {
            throw new RuntimeException(e);
        }

        return signedJWT.serialize();
    }
}
