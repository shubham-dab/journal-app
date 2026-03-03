package com.shubham.journalapp.service;

import com.shubham.journalapp.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceImplTests {
    @InjectMocks
    private UserDetailsServiceImpl userDetailsService;

    @Mock
    private UserRepository userRepository;

    @Test
    void loadUserByUsernameTest() {
        com.shubham.journalapp.entity.User fakeUser = new com.shubham.journalapp.entity.User();
        fakeUser.setUsername("fakeUsername");
        fakeUser.setPassword("fakePassword");
        fakeUser.setRoles(new ArrayList<>());

        when(userRepository.findByUsername(anyString())).thenReturn(fakeUser);

        UserDetails user = userDetailsService.loadUserByUsername("ram");
        assertNotNull(user);
    }
}
