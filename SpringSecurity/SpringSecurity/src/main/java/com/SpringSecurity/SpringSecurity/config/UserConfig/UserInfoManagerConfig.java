package com.SpringSecurity.SpringSecurity.config.UserConfig;

import com.SpringSecurity.SpringSecurity.repo.UserInfoRepo;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@Configuration

public class UserInfoManagerConfig implements UserDetailsService {

    private final UserInfoRepo userInfoRepo;  // This will be injected by Spring
    public UserInfoManagerConfig(UserInfoRepo userInfoRepo) {
        this.userInfoRepo = userInfoRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String emailId) throws UsernameNotFoundException {
        return userInfoRepo
                .findByEmailId(emailId)
                .map(UserInfoConfig::new)
                .orElseThrow(() -> new UsernameNotFoundException("UserEmail: " + emailId + " does not exist"));
    }
}
