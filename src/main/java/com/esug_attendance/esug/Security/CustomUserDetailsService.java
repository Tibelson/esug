package com.esug_attendance.esug.Security;

import com.esug_attendance.esug.Repository.UserRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String universityId)
            throws UsernameNotFoundException {

        return userRepository.findByUniversityId(universityId)
                .map(UserDetailsService::new)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));
    }
}