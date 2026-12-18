package com.example.demo;

import com.example.demo.entity.Account;
import com.example.demo.repository.BankRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class BankControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private BankRepository bankRepo;

    @BeforeEach
    void setUp() {
        Account acc = new Account();
        acc.setAccountNumber(2001);
        acc.setBalance(1000);
        acc.setAccountHolderName("Test User");
        bankRepo.save(acc);
    }

    @Test
    void testCreateAccount() throws Exception {
        Account acc = new Account();
        acc.setAccountNumber(2002);
        acc.setBalance(1000);
        acc.setAccountHolderName("New User");

        mockMvc.perform(post("/api/accounts/createAccount")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(acc)))
                .andExpect(status().isOk())
                .andExpect(content().string("Account created successfully"));
    }

    @Test
    void testDeposit() throws Exception {
        mockMvc.perform(put("/api/accounts/deposit/2001")
                .param("amount", "500"))
                .andExpect(status().isOk())
                .andExpect(content().string("Deposit successful"));
    }

    @Test
    void testWithdraw() throws Exception {
        mockMvc.perform(put("/api/accounts/withdraw/2001")
                .param("amount", "300"))
                .andExpect(status().isOk())
                .andExpect(content().string("Withdrawal successful"));
    }

    @Test
    void testOverdraftRejected() throws Exception {
        mockMvc.perform(put("/api/accounts/withdraw/2001")
                .param("amount", "10000"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testUnknownIdReturns404() throws Exception {
        mockMvc.perform(get("/api/accounts/9999"))
                .andExpect(status().isNotFound());
    }
}
