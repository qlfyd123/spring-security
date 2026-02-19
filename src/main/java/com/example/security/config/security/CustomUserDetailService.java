package com.example.security.config.security;

import com.example.security.exception.ApplicationException;
import com.example.security.exception.MemberException;
import com.example.security.repository.entity.UserEntity;
import com.example.security.repository.jparepository.UserRepository;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class CustomUserDetailService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    @NonNull
    public UserDetails loadUserByUsername(@NonNull String userId) throws UsernameNotFoundException {
        UserEntity user = userRepository.findByUserId(userId)
            .orElseThrow(() -> ApplicationException.from(MemberException.MEMBER_NOT_AUTHORIZED));

        return new CustomUserDetails(user.getUserId(), user.getPassword(), user.getRole());
    }
}
