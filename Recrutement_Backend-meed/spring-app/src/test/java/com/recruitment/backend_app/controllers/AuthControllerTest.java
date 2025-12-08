package com.recruitment.backend_app.controllers;

import com.recruitment.backend_app.dtos.auth.AuthResponse;
import com.recruitment.backend_app.dtos.auth.LoginRequest;
import com.recruitment.backend_app.dtos.auth.RegisterRequest;
import com.recruitment.backend_app.services.AuthService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AuthController.class)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuthService authService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void register_ShouldReturnAuthResponse_WhenValidRequest() throws Exception {
        RegisterRequest request = new RegisterRequest();
        AuthResponse expectedResponse = new AuthResponse();
        
        when(authService.register(any(RegisterRequest.class))).thenReturn(expectedResponse);

        mockMvc.perform(post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    void register_ShouldReturnBadRequest_WhenInvalidRequest() throws Exception {
        mockMvc.perform(post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void login_ShouldReturnAuthResponse_WhenValidRequest() throws Exception {
        LoginRequest request = new LoginRequest();
        AuthResponse expectedResponse = new AuthResponse();
        
        when(authService.login(any(LoginRequest.class))).thenReturn(expectedResponse);

        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

//     @Test
//     void login_ShouldReturnBadRequest_WhenInvalidRequest() throws Exception {
//         mockMvc.perform(post("/api/auth/login")
//                 .contentType(MediaType.APPLICATION_JSON)
//                 .content("{}"))
//                 .andExpected(status().isBadRequest());
//     }

    @Test
    void refresh_ShouldReturnAuthResponse_WhenValidToken() throws Exception {
        String token = "valid-token";
        AuthResponse expectedResponse = new AuthResponse();
        
        when(authService.refresh(token)).thenReturn(expectedResponse);

        mockMvc.perform(post("/api/auth/refresh")
                .param("token", token))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    void refresh_ShouldReturnBadRequest_WhenEmptyToken() throws Exception {
        mockMvc.perform(post("/api/auth/refresh")
                .param("token", ""))
                .andExpect(status().isBadRequest());
    }

    @Test
    void refresh_ShouldReturnBadRequest_WhenNoTokenParameter() throws Exception {
        mockMvc.perform(post("/api/auth/refresh"))
                .andExpect(status().isBadRequest());
    }
}