package dev.marshallBits.breakingBadApi.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest
public class JwtUtilTest {

    @Autowired
    JwtUtil jwtUtil;

    @Test
    public void generateToken() {
        String token = jwtUtil.generateToken("PacoPaquito", "ROLE_ADMIN");

        System.out.println(token);
    }
}
