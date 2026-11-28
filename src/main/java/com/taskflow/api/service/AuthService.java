package com.taskflow.api.service;

import com.taskflow.api.dto.RegisterRequestDTO;
import com.taskflow.api.dto.UserResponseDTO;
import com.taskflow.api.exception.DuplicateResourceException;
import com.taskflow.api.model.User;
import com.taskflow.api.repository.UserRepository;
import com.taskflow.api.security.JwtProvider;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtProvider jwtProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtProvider = jwtProvider;
    }

    @Transactional
    public UserResponseDTO register(RegisterRequestDTO requestDTO) {
        if ("admin".equalsIgnoreCase(requestDTO.username())
                || userRepository.existsByUsernameIgnoreCase(requestDTO.username())) {
            throw new DuplicateResourceException(
                    "El nombre de usuario ya está en uso: " + requestDTO.username());
        }
        // Se guarda el hash de la contraseña, nunca el texto original
        User user = new User(requestDTO.username(), passwordEncoder.encode(requestDTO.password()));
        User saved = userRepository.save(user);
        return UserResponseDTO.fromEntity(saved);
    }

    @Transactional(readOnly = true)
    public Optional<String> login(String username, String password) {
        // Usuario fijo de la guía 5.1
        if ("admin".equals(username) && "admin123".equals(password)) {
            return Optional.of(jwtProvider.generateToken(username));
        }
        // Usuarios registrados en la base de datos
        return userRepository.findByUsernameIgnoreCase(username)
                .filter(user -> passwordEncoder.matches(password, user.getPassword()))
                .map(user -> jwtProvider.generateToken(user.getUsername()));
    }
}