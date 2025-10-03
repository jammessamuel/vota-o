package com.example.coopvote.entity;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "voto", uniqueConstraints = {@UniqueConstraint(columnNames = {"pauta_id", "associado_id"})})
public class Voto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "pauta_id", nullable = false)
    private Pauta pauta;

    @Column(name = "associado_id", nullable = false)
    private String associadoId;

    @Column(nullable = false)
    private String opcao;

    private OffsetDateTime momento;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Pauta getPauta() { return pauta; }
    public void setPauta(Pauta pauta) { this.pauta = pauta; }
    public String getAssociadoId() { return associadoId; }
    public void setAssociadoId(String associadoId) { this.associadoId = associadoId; }
    public String getOpcao() { return opcao; }
    public void setOpcao(String opcao) { this.opcao = opcao; }
    public OffsetDateTime getMomento() { return momento; }
    public void setMomento(OffsetDateTime momento) { this.momento = momento; }
}
