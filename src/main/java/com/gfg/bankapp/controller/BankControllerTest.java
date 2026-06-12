package com.gfg.bankapp.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Unit tests for BankController endpoints using MockMvc.
 */
@SpringBootTest
@AutoConfigureMockMvc
class BankControllerTest {

    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    @Autowired
    private MockMvc mockMvc;

    @Test
    void depositShouldReturnUpdatedBalance() throws Exception {
        mockMvc.perform(get("/bank/deposit")
                        .param("balance", "100")
                        .param("amount", "50"))
                .andExpect(status().isOk())
                .andExpect(content().string("150"));
    }

    @Test
    void withdrawShouldReturnUpdatedBalance() throws Exception {
        mockMvc.perform(get("/bank/withdraw")
                        .param("balance", "100")
                        .param("amount", "30"))
                .andExpect(status().isOk())
                .andExpect(content().string("70"));
    }

    @Test
    void withdrawShouldAllowOverdraftWithNegativeBalance() throws Exception {
        mockMvc.perform(get("/bank/withdraw")
                        .param("balance", "50")
                        .param("amount", "100"))
                .andExpect(status().isOk())
                .andExpect(content().string("-50")); // current logic allows overdraft
    }
}
