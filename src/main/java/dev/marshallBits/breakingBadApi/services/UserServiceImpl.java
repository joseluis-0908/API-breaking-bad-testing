package dev.marshallBits.breakingBadApi.services;

import dev.marshallBits.breakingBadApi.dto.CreateUserDTO;
import dev.marshallBits.breakingBadApi.dto.LoginResponseDTO;
import dev.marshallBits.breakingBadApi.models.User;
import dev.marshallBits.breakingBadApi.models.UserRole;
import dev.marshallBits.breakingBadApi.repositories.UserRepository;
import dev.marshallBits.breakingBadApi.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;



@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    JwtUtil jwtUtil;


    @Override
    public User registerUser(CreateUserDTO user) {
        if (userRepository.findByUsername(user.getUserName()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El usuario ya existe");
        }
        User newUser = new User();
        newUser.setRole(UserRole.ROLE_USER);
        newUser.setUsername(user.getUserName());
        newUser.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(newUser);
    }

    @Override
    public LoginResponseDTO authenticateUser(CreateUserDTO loginUser) { // Hola1234
        User existingUser = userRepository.findByUsername(loginUser.getUserName()).orElseThrow(() -> new
                ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario o contraseña incorrecto "));
        // la contraseña no es correcta
        // existing user.getPassword sera: $2a$10$t3DvsfJ9TfVGM94L9/nb/OMFlpzDAqxALJc0Gd7fMfdYsXGWCSRmO
        if (!passwordEncoder.matches(loginUser.getPassword(), existingUser.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario o contraseña incorrecto ");
        }
        // Si el código se sigue ejecutando la contraseña es correcta
        String token = jwtUtil.generateToken(existingUser.getUsername(), existingUser.getRole().name());

        System.out.println("Este es la prueba: " +
                LoginResponseDTO.builder()
                        .token(token)
                        .username(existingUser.getUsername())
                        .build()
        );

        return LoginResponseDTO.builder()
                .token(token)
                .username(existingUser.getUsername())
                .build();
    }
}
