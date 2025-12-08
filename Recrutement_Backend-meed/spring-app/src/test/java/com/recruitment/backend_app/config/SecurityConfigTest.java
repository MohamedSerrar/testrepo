package com.recruitment.backend_app.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.web.SecurityFilterChain;
// import org.springframework.test.context.junit.jupiter.SpringJUnitTest;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SecurityConfigTest {

    @Mock
    private HttpSecurity httpSecurity;

//     @Test
//     void testSecurityFilterChain() throws Exception {
//         SecurityConfig securityConfig = new SecurityConfig();
//         
//         when(httpSecurity.csrf(any())).thenReturn(httpSecurity);
//         when(httpSecurity.authorizeHttpRequests(any())).thenReturn(httpSecurity);
//         when(httpSecurity.build()).thenReturn(mock(SecurityFilterChain.class));
//         
//         SecurityFilterChain result = securityConfig.securityFilterChain(httpSecurity);
//         
//         assertNotNull(result);
//         verify(httpSecurity).csrf(any());
//         verify(httpSecurity).authorizeHttpRequests(any());
//         verify(httpSecurity).build();
//     }

    @Test
    void testPasswordEncoder() {
        SecurityConfig securityConfig = new SecurityConfig();
        
        PasswordEncoder result = securityConfig.passwordEncoder();
        
        assertNotNull(result);
        assertTrue(result instanceof BCryptPasswordEncoder);
    }

    @Test
    void testPasswordEncoderFunctionality() {
        SecurityConfig securityConfig = new SecurityConfig();
        PasswordEncoder encoder = securityConfig.passwordEncoder();
        
        String rawPassword = "testPassword";
        String encodedPassword = encoder.encode(rawPassword);
        
        assertNotNull(encodedPassword);
        assertNotEquals(rawPassword, encodedPassword);
        assertTrue(encoder.matches(rawPassword, encodedPassword));
        assertFalse(encoder.matches("wrongPassword", encodedPassword));
    }
}