package com.example.coopvote.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Component
public class CPFClient {
    private final WebClient webClient = WebClient.builder().baseUrl("https://user-info.herokuapp.com").build();

    public String verificar(String cpf) {
        try {
            var resp = webClient.get().uri("/users/{cpf}", cpf).retrieve().bodyToMono(UserInfoResponse.class).block();
            if (resp == null) throw new RuntimeException("Resposta nula do serviço CPF");
            return resp.getStatus();
        } catch (WebClientResponseException.NotFound nf) {
            throw new RuntimeException("CPF inválido ou não encontrado");
        } catch (Exception e) {
            throw new RuntimeException("Erro ao verificar CPF: " + e.getMessage());
        }
    }

    private static class UserInfoResponse {
        private String status;
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }
}
