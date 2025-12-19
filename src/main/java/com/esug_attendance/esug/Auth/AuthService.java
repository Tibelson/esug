package com.esug_attendance.esug.Auth;
import com.esug_attendance.esug.Auth.DTO.*;
import com.esug_attendance.esug.Repository.UserRepository;
import com.esug_attendance.esug.Security.JwtUtil;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.esug_attendance.esug.Entity.User;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       AuthenticationManager authenticationManager,
                       JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    public void register(RegisterRequest request) {

        if (userRepository.existsByUniversityId(request.getUniversityId())) {
            throw new RuntimeException("User already exists");
        }

        User user = new User();
        user.setUniversityId(request.getUniversityId());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        userRepository.save(user);
    }

    public AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUniversityId(),
                        request.getPassword()
                )
        );

        var user = userRepository
                .findByUniversityId(request.getUniversityId())
                .orElseThrow();

        String token = jwtUtil.generateToken(
                user.getUniversityId(),
                user.getRole().name()
        );

        return new AuthResponse(token);
    }
}

