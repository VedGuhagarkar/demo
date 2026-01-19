package com.example.demo.security;

import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.model.AppUser;
import com.example.demo.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService 
{

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) 
    {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException 
    {

        AppUser appUser = userRepository.findFirstByUsername(username)
                .orElseThrow(() ->new UsernameNotFoundException("User not found"));

        return new User(appUser.getUsername(), 
                appUser.getPassword(), 
                List.of(new SimpleGrantedAuthority(appUser.getRole())));
    }
}
