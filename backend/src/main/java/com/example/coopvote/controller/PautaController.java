package com.example.coopvote.controller;

import com.example.coopvote.dto.*;
import com.example.coopvote.entity.Pauta;
import com.example.coopvote.entity.Sessao;
import com.example.coopvote.service.PautaService;
import com.example.coopvote.service.SessaoService;
import com.example.coopvote.service.VotoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/pautas")
public class PautaController {
    private final PautaService pautaService;
    private final SessaoService sessaoService;
    private final VotoService votoService;

    public PautaController(PautaService pautaService, SessaoService sessaoService, VotoService votoService) {
        this.pautaService = pautaService;
        this.sessaoService = sessaoService;
        this.votoService = votoService;
    }

    @PostMapping
    public ResponseEntity<PautaDTO> criar(@RequestBody PautaDTO dto) {
        Pauta p = new Pauta();
        p.setTitulo(dto.titulo());
        p.setDescricao(dto.descricao());
        Pauta saved = pautaService.criar(p);
        return ResponseEntity.ok(new PautaDTO(saved.getId(), saved.getTitulo(), saved.getDescricao()));
    }

    @GetMapping
    public ResponseEntity<List<PautaDTO>> listar() {
        var list = pautaService.listar().stream().map(p -> new PautaDTO(p.getId(), p.getTitulo(), p.getDescricao())).collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @PostMapping("/{id}/sessao")
    public ResponseEntity<SessaoDTO> abrirSessao(@PathVariable Long id, @RequestBody(required = false) SessaoOpenDTO body) {
        long duracao = (body == null || body.duracaoSegundos() == null) ? 60L : body.duracaoSegundos();
        Sessao s = sessaoService.abrirSessao(id, duracao);
        return ResponseEntity.ok(new SessaoDTO(s.getId(), s.getInicio(), s.getFim(), s.isEncerrada()));
    }

    @GetMapping("/{id}/resultado")
    public ResponseEntity<ResultadoDTO> resultado(@PathVariable Long id) {
        long sim = votoService.countVotos(id, "SIM");
        long nao = votoService.countVotos(id, "NAO");
        return ResponseEntity.ok(new ResultadoDTO(id, sim, nao));
    }
}
