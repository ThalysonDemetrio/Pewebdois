package br.edu.ifpb.sistema_perguntas.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "corridas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Corrida {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String titulo;
    
    @Column(columnDefinition = "TEXT")
    private String descricao;
    
    @Column(nullable = false)
    private Integer totalPerguntas;
    
    @Column(nullable = false)
    private Integer tempoLimite; // em segundos
    
    @Column(nullable = false)
    private Boolean ativa = true;
    
    @Column(name = "criada_em")
    private LocalDateTime criadaEm;
    
    @Column(name = "atualizada_em")
    private LocalDateTime atualizadaEm;
    
    @PrePersist
    protected void onCreate() {
        criadaEm = LocalDateTime.now();
        atualizadaEm = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        atualizadaEm = LocalDateTime.now();
    }
}
