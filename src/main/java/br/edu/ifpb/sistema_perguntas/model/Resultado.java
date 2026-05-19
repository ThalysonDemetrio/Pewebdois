package br.edu.ifpb.sistema_perguntas.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "resultados")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Resultado {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private UsuarioEntity usuario;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "corrida_id", nullable = false)
    private Corrida corrida;
    
    @Column(nullable = false)
    private Integer pontuacao; // Total de pontos
    
    @Column(nullable = false)
    private Integer perguntasRespondidas; // Quantas foram respondidas
    
    @Column(nullable = false)
    private Integer totalPerguntas; // Total disponível
    
    @Column(nullable = false)
    private Integer percentualAcerto; // Percentual de acerto
    
    @Column(nullable = false)
    private Boolean passou; // true se >= 60%
    
    @Column(nullable = false)
    private Long tempoDispendido; // Tempo em segundos
    
    @Column(nullable = false, updatable = false)
    private LocalDateTime dataTentativa;
    
    @PrePersist
    protected void onCreate() {
        dataTentativa = LocalDateTime.now();
    }
}
