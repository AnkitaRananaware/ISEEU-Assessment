package com.example.library.controller;
import com.example.library.config.TestSecurityConfig;
import com.example.library.dto.UserRegisterDTO;
import com.example.library.entity.UserEntity;
import com.example.library.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;



@WebMvcTest(AuthController.class)
@Import(TestSecurityConfig.class)  // Import the in-memory test user
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    private UserRegisterDTO userDTO;
    private UserEntity savedUser;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        userDTO = new UserRegisterDTO();
        userDTO.setUsername("Ankita");
        userDTO.setPassword("Ankit@1234");
        userDTO.setRole("USER");

        savedUser = new UserEntity();
        savedUser.setId(1L);
        savedUser.setUsername("Ankita");
        savedUser.setPassword("Ankit@1234");
        savedUser.setRole("USER");
    }

    @Test
    void register_ShouldReturnCreated_WhenValidRequest() throws Exception {
        when(userService.register(any(UserRegisterDTO.class))).thenReturn(savedUser);

        /*mockMvc.perform(post("/api/auth/register")
                        .with(httpBasic("admin", "adminpass")) // Basic Auth credentials
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"john\",\"password\":\"password\"}"))
                .andExpect(status().isCreated())
                .andExpect(content().string("User registered with id 1"));*/
        mockMvc.perform(post("/api/auth/register")
                        .with(httpBasic("admin", "adminpass"))  // Test user credentials
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userDTO)))
                .andExpect(status().isCreated())
                .andExpect(content().string("User registered with id 1"));
        ;

    }

    @Test
    void login_ShouldReturnSuccess_WhenAuthenticated() throws Exception {
        mockMvc.perform(get("/api/auth/login")
                        .with(httpBasic("admin", "adminpass")))  // Test user credentials
                .andExpect(status().isOk())
                .andExpect(content().string("Login successful! You are authenticated via Basic Auth."));


    }

    @Test
    void login_ShouldFail_WhenNoAuthProvided() throws Exception {
        mockMvc.perform(get("/api/auth/login"))
                .andExpect(status().isUnauthorized());
    }
}

