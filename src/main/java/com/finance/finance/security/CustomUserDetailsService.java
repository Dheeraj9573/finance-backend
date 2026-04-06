package com.finance.finance.security;

import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // Dummy user (replace later with DB)
        return new User(
                "admin",
                "{noop}password",
                Collections.emptyList()
        );
    }
}