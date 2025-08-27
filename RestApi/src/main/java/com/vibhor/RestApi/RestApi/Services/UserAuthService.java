package com.vibhor.RestApi.RestApi.Services;

import com.vibhor.RestApi.RestApi.Models.UserAuth;
import com.vibhor.RestApi.RestApi.repository.UserAuthRepository;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserAuthService {
    private final UserAuthRepository userAuthRepository;

    public UserAuthService(UserAuthRepository userAuthRepository) {
        this.userAuthRepository = userAuthRepository;
    }

    public UserAuth findUserAuthByUsername(String username) throws UsernameNotFoundException{
        return userAuthRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("Username dowes not exist"));
    }

    public UserAuth save(UserAuth userAuth) {
        return userAuthRepository.save(userAuth);
    }
}
