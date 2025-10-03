package com.example.coopvote.service;

import com.example.coopvote.entity.Pauta;
import com.example.coopvote.repository.PautaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PautaService {
    private final PautaRepository pautaRepository;

    public PautaService(PautaRepository pautaRepository) {
        this.pautaRepository = pautaRepository;
    }

    public Pauta criar(Pauta p) { return pautaRepository.save(p); }
    public Optional<Pauta> buscar(Long id) { return pautaRepository.findById(id); }
    public List<Pauta> listar() { return pautaRepository.findAll(); }
}
