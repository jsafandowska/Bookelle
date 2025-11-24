package com.bookelle.config.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.bookelle.exception.UserLockedException;
import com.bookelle.security.model.UserAccount;
import com.bookelle.security.repository.UserRepository;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Collections;

@Service
@Slf4j
public class MyUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    private final int lockDurationMinutes;


    public MyUserDetailsService(UserRepository userRepository, @Value("${user.lock.duration.minutes}") int lockDurationMinutes) {
        this.userRepository = userRepository;
        this.lockDurationMinutes = lockDurationMinutes;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserAccount user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        log.debug("USER {}, isLocked = {}, lockoutUntil = {}", user.getUsername(), user.isLocked(), user.getLockoutUntil());
        if (user.isLocked()) {
            throw new UserLockedException("User is locked until: " + user.getLockoutUntil());
        }

        GrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + user.getRole().name());
        return User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .authorities(Collections.singleton(authority))
                .build();
    }

    @Transactional
    public void handleFailedLogin(String username) {
        userRepository.findByUsername(username).ifPresent(user -> {
            log.debug("[BEFORE] user={} attempts={} firstFailedLoginTime={} lockoutUntil={}",
                    user.getUsername(),
                    user.getLoginAttempts(),
                    user.getFirstFailedLoginTime(),
                    user.getLockoutUntil());

            if (user.isLocked() && user.getLockoutUntil().isAfter(LocalDateTime.now())) {
                throw new UserLockedException("User is locked until: " + user.getLockoutUntil());
            }

            LocalDateTime now = LocalDateTime.now();

            if (user.getFirstFailedLoginTime() == null) {
                user.setFirstFailedLoginTime(now);
                user.setLoginAttempts(1);

            } else {
                long minutesBetween = ChronoUnit.MINUTES.between(user.getFirstFailedLoginTime(), now);
                if (minutesBetween <= 5) {
                    user.incrementLoginAttempts();
                } else {
                    user.setFirstFailedLoginTime(now);
                    user.setLoginAttempts(1);
                }
            }

            if (user.getLoginAttempts() >= 3) {
                user.lockForDuration(lockDurationMinutes);
                log.debug("LOCKING {} UNTIL {}", user.getUsername(), user.getLockoutUntil());
                user.resetLoginAttempts();
                user.setFirstFailedLoginTime(null);
            }

            userRepository.save(user);

            log.debug("[AFTER] user={} attempts={} firstFailedLoginTime={} lockoutUntil={}",
                    user.getUsername(),
                    user.getLoginAttempts(),
                    user.getFirstFailedLoginTime(),
                    user.getLockoutUntil());
        });
    }


    @Transactional
    public void handleSuccessfulLogin(String username) {
        userRepository.findByUsername(username).ifPresent(user -> {
            user.resetLoginAttempts();
            user.setFirstFailedLoginTime(null);
            userRepository.save(user);
        });
    }
}