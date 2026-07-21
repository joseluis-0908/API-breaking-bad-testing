package dev.marshallBits.breakingBadApi.config;
import org.junit.jupiter.api.Test;
import  org.springframework.security.crypto.password.PasswordEncoder;

public class PasswordEncoderTest {

  //Para tener acceso el password encoder sin tner que ejecutr toda la app
    private final SecurityConfig securityConfig =  new SecurityConfig();
    private final PasswordEncoder passwordEncoder =  securityConfig.passwordEncoder();

    @Test
    void rawPasswordTest() {
        String rawPassword = "Hello1234";

        String encodedPassword = passwordEncoder.encode(rawPassword);

        System.out.println("Este es el password original: " + rawPassword);
        System.out.println("Este es el password codificado: " + encodedPassword.length());
        System.out.println("Password Correcto: " + passwordEncoder.matches("Hello1234", encodedPassword));

    }

}
