package com.example.coopvote.service;

import com.example.coopvote.entity.Pauta;
import com.example.coopvote.entity.Sessao;
import com.example.coopvote.repository.SessaoRepository;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;

@Service
public class SessaoService {
    private final SessaoRepository sessaoRepository;
    private final PautaService pautaService;
    private final ThreadPoolTaskScheduler scheduler;
    private final VotoService votoService;

    private final Map<Long, ScheduledFuture<?>> tasks = new HashMap<>();

    public SessaoService(SessaoRepository sessaoRepository, PautaService pautaService,
                         ThreadPoolTaskScheduler scheduler, VotoService votoService) {
        this.sessaoRepository = sessaoRepository;
        this.pautaService = pautaService;
        this.scheduler = scheduler;
        this.votoService = votoService;
    }

    public Sessao abrirSessao(Long pautaId, long duracaoSegundos) {
        Pauta pauta = pautaService.buscar(pautaId).orElseThrow(() -> new IllegalArgumentException("Pauta não encontrada"));
        if (pauta.getSessao() != null && !pauta.getSessao().isEncerrada()) {
            throw new IllegalArgumentException("Já existe sessão aberta para essa pauta");
        }

        Sessao s = new Sessao();
        s.setPauta(pauta);
        s.setInicio(OffsetDateTime.now(ZoneOffset.UTC));
        s.setFim(s.getInicio().plusSeconds(duracaoSegundos));
        s.setEncerrada(false);
        Sessao saved = sessaoRepository.save(s);
        pauta.setSessao(saved);

        ScheduledFuture<?> future = scheduler.schedule(() -> encerrarSessao(saved.getId()), Date.from(saved.getFim().toInstant()));
        tasks.put(saved.getId(), future);
        return saved;
    }

    public void encerrarSessao(Long sessaoId) {
        sessaoRepository.findById(sessaoId).ifPresent(sessao -> {
            if (!sessao.isEncerrada()) {
                sessao.setEncerrada(true);
                sessaoRepository.save(sessao);
                long sim = votoService.countVotos(sessao.getPauta().getId(), "SIM");
                long nao = votoService.countVotos(sessao.getPauta().getId(), "NAO");
                System.out.println("Sessão encerrada: pauta=" + sessao.getPauta().getId() + " sim=" + sim + " nao=" + nao);
            }
        });
    }
}
