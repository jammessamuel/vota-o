package com.example.coopvote.controller;

import com.example.coopvote.dto.VotoDTO;
import com.example.coopvote.service.VotoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/votos")
public class VotoController {
    private final VotoService votoService;

    public VotoController(VotoService votoService) { this.votoService = votoService; }

    @PostMapping
    public ResponseEntity<String> votar(@RequestBody VotoDTO dto) {
        votoService.registrarVoto(dto.pautaId(), dto.associadoId(), dto.opcao(), dto.cpf());
        return ResponseEntity.ok("Voto registrado");
    }
}
