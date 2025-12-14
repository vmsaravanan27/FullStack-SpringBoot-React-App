//package com.smd.user.management;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
//import org.springframework.http.MediaType;
//import org.springframework.test.web.servlet.MockMvc;
//
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//class AuthFlowIntegrationTest {
//
//    @Autowired
//    MockMvc mockMvc;
//
//    @Test
//    void loginThenCallProtectedEndpoint() throws Exception {
//        var login = mockMvc.perform(post("/auth/login")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("{\"email\":\"sara@example.com\",\"password\":\"password\"}"))
//                .andExpect(status().isOk())
//                .andReturn()
//                .getResponse()
//                .getContentAsString();
//
//        String token = login.replace("{\"token\":\"", "").replace("\"}", "");
//
//        mockMvc.perform(get("/api/me").header("Authorization", "Bearer " + token))
//                .andExpect(status().isOk());
//    }
//}
