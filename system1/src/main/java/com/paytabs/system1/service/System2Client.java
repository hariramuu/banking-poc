package com.paytabs.system1.service;

import com.paytabs.system1.dto.TransactionRequest;
import com.paytabs.system1.dto.TransactionResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class System2Client {
    private final WebClient webClient;

    public System2Client(@Value("${system2.url}") String system2Url) {
        this.webClient = WebClient.builder()
                .baseUrl(system2Url)
                .build();
    }

    public TransactionResponse processTransaction(TransactionRequest request) {
        try {
            return webClient.post()
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(TransactionResponse.class)
                    .block();
        } catch (Exception e) {
            return new TransactionResponse("declined", "System 2 unavailable: " + e.getMessage(), null);
        }
    }
}



