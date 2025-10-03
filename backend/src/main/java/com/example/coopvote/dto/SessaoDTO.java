package com.example.coopvote.dto;

import java.time.OffsetDateTime;
public record SessaoDTO(Long id, OffsetDateTime inicio, OffsetDateTime fim, boolean encerrada) {}
