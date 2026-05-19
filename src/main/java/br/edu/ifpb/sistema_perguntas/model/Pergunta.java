package br.edu.ifpb.sistema_perguntas.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "perguntas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pergunta {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "corrida_id", nullable = false)
    private Corrida corrida;
    
    @Column(nullable = false, columnDefinition = "TEXT")
    private String enunciado;
    
    @Column(nullable = false)
    private String opcaoA;
    
    @Column(nullable = false)
    private String opcaoB;
    
    @Column(nullable = false)
    private String opcaoC;
    
    @Column(nullable = false)
    private String opcaoD;
    
    @Column(nullable = false)
    private String respostaCorreta; // A, B, C ou D
    
    @Column(nullable = false)
    private Integer ordem; // Ordem da pergunta na corrida
}
