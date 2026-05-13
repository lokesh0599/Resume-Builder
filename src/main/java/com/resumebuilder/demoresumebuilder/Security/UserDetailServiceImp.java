package com.resumebuilder.demoresumebuilder.Security;

import com.resumebuilder.demoresumebuilder.Entity.User;
import com.resumebuilder.demoresumebuilder.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserDetailServiceImp implements UserDetailsService {
    private final UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user= userRepository.findByUsername(username);
        if(user != null){
            return org.springframework.security.core.userdetails.User.withUsername(user.getUsername())
                    .password(user.getPassword())
                    .authorities(user.getRoles().stream().map(roleType ->
                            new SimpleGrantedAuthority(roleType.name()))
                            .collect(Collectors.toUnmodifiableList()))
                    .build();
        }
        throw new UsernameNotFoundException("User Not Found With Username:  "+username);

    }
}
