package com.example.coopvote.dto;

public record PautaDTO(Long id, String titulo, String descricao) {
    public PautaDTO(String titulo, String descricao) { this(null, titulo, descricao); }
}
