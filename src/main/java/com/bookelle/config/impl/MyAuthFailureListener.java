package com.bookelle.config.impl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AuthenticationFailureBadCredentialsEvent;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class MyAuthFailureListener {

    private final MyUserDetailsService myUserDetailsService;

    public MyAuthFailureListener(MyUserDetailsService service) {
        this.myUserDetailsService = service;
    }

    @EventListener
    public void onFailureBadCredentials(AuthenticationFailureBadCredentialsEvent event) {
        Object principal = event.getAuthentication().getPrincipal();

        String username = (principal instanceof String)
                ? (String) principal
                : event.getAuthentication().getName();

        log.debug("onFailureBadCredentials for user={}", username);
        myUserDetailsService.handleFailedLogin(username);
    }
}
