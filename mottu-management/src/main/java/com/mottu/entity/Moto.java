package com.mottu.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "motos")
public class Moto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Placa é obrigatória")
    @Column(unique = true, nullable = false)
    private String placa;

    @NotBlank(message = "Modelo é obrigatório")
    private String modelo;

    @NotBlank(message = "Cor é obrigatória")
    private String cor;

    @NotNull(message = "Ano é obrigatório")
    private Integer ano;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusMoto status = StatusMoto.DISPONIVEL;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LocalizacaoMoto localizacao = LocalizacaoMoto.PATIO_CENTRAL;

    private Double bateria = 100.0;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Enums
    public enum StatusMoto {
        DISPONIVEL, ALUGADA, MANUTENCAO, INDISPONIVEL
    }

    public enum LocalizacaoMoto {
        PATIO_CENTRAL, PATIO_NORTE, PATIO_SUL, EM_TRANSITO
    }

    // Construtores
    public Moto() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public Moto(String placa, String modelo, String cor, Integer ano) {
        this();
        this.placa = placa;
        this.modelo = modelo;
        this.cor = cor;
        this.ano = ano;
    }

    // Getters e Setters
    // [INSERIR TODOS OS GETTERS/SETTERS AQUI]

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
