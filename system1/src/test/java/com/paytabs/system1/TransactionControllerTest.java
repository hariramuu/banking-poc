package com.paytabs.system1;

import com.paytabs.system1.dto.TransactionRequest;
import com.paytabs.system1.dto.TransactionResponse;
import com.paytabs.system1.service.System2Client;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureWebMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureWebMvc
class TransactionControllerTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @MockBean
    private System2Client system2Client;

    private MockMvc mockMvc;

    @Test
    void testUnsupportedCardRange() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        TransactionRequest request = new TransactionRequest();
        request.setCardNumber("5123456789012345");
        request.setPin("1234");
        request.setAmount(100.0);
        request.setType("withdraw");

        mockMvc.perform(post("/api/transaction")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"cardNumber\":\"5123456789012345\",\"pin\":\"1234\",\"amount\":100.0,\"type\":\"withdraw\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("declined"))
                .andExpect(jsonPath("$.reason").value("Card range not supported"));
    }

    @Test
    void testValidCardRouting() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        TransactionResponse mockResponse = new TransactionResponse("success", "Transaction successful", 4900.0);
        when(system2Client.processTransaction(any(TransactionRequest.class))).thenReturn(mockResponse);

        mockMvc.perform(post("/api/transaction")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"cardNumber\":\"4123456789012345\",\"pin\":\"1234\",\"amount\":100.0,\"type\":\"withdraw\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("success"))
                .andExpect(jsonPath("$.balance").value(4900.0));
    }
}



