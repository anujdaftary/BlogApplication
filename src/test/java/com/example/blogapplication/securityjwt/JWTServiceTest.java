package com.example.blogapplication.securityjwt;

import com.example.blogapplication.Security.jwt.JWTService;
import org.junit.jupiter.api.Test;

public class JWTServiceTest {
    private JWTService jwtService = new JWTService();

    @Test
    void canCreateJWTFromUserID(){
        var userId = 1112;
        var jwt = jwtService.createJWT(userId);

    }

//    @Test
//    void canVerifyJWT() {
//        var jwt = "eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJzdWIiOiIxMTEyIn0.OXtVbtIYFMSiIkraopI7Pu5iWJRNPyBX1Oa7kFffAKc";
//        var userId = jwtService.getUser
//    }
}
