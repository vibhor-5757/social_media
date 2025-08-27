package com.vibhor.RestApi.RestApi.Services;

import com.vibhor.RestApi.RestApi.Models.UserAuth;
import com.vibhor.RestApi.RestApi.Models.UserPrincipal;
import com.vibhor.RestApi.RestApi.repository.UserAuthRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {
    private final UserAuthRepository userAuthRepo;

    public UserDetailsService(UserAuthRepository userAuthRepo){
        this.userAuthRepo=userAuthRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserAuth userAuth = userAuthRepo.findByUsername(username)
                .orElseThrow(
                        () -> new UsernameNotFoundException("User Not Found")
                );
        return new UserPrincipal(userAuth);
    }
}
