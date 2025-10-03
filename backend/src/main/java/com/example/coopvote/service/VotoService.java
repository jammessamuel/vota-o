package com.example.coopvote.service;

import com.example.coopvote.client.CPFClient;
import com.example.coopvote.entity.Pauta;
import com.example.coopvote.entity.Sessao;
import com.example.coopvote.entity.Voto;
import com.example.coopvote.exception.BusinessException;
import com.example.coopvote.repository.VotoRepository;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;

@Service
public class VotoService {
    private final VotoRepository votoRepository;
    private final PautaService pautaService;
    private final CPFClient cpfClient;

    public VotoService(VotoRepository votoRepository, PautaService pautaService, CPFClient cpfClient) {
        this.votoRepository = votoRepository;
        this.pautaService = pautaService;
        this.cpfClient = cpfClient;
    }

    public Voto registrarVoto(Long pautaId, String associadoId, String opcao, String cpf) {
        Pauta pauta = pautaService.buscar(pautaId).orElseThrow(() -> new BusinessException("Pauta não encontrada"));
        Sessao sessao = pauta.getSessao();
        if (sessao == null || sessao.isEncerrada() || sessao.getFim().isBefore(OffsetDateTime.now(ZoneOffset.UTC))) {
            throw new BusinessException("Sessão não está aberta");
        }

        if (cpf != null && !cpf.isBlank()) {
            String status = cpfClient.verificar(cpf);
            if (!"ABLE_TO_VOTE".equals(status)) {
                throw new BusinessException("Associado não habilitado a votar: " + status);
            }
        }

        votoRepository.findByPautaIdAndAssociadoId(pautaId, associadoId).ifPresent(v -> {
            throw new BusinessException("Associado já votou nesta pauta");
        });

        Voto v = new Voto();
        v.setPauta(pauta);
        v.setAssociadoId(associadoId);
        v.setOpcao(opcao.equalsIgnoreCase("SIM") ? "SIM" : "NAO");
        v.setMomento(OffsetDateTime.now(ZoneOffset.UTC));
        return votoRepository.save(v);
    }

    public long countVotos(Long pautaId, String opcao) {
        return votoRepository.countByPautaIdAndOpcao(pautaId, opcao);
    }
}
