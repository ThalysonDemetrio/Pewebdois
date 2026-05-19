package br.edu.ifpb.sistema_perguntas.repository;

import br.edu.ifpb.sistema_perguntas.entity.UsuarioEntity;
import br.edu.ifpb.sistema_perguntas.model.Corrida;
import br.edu.ifpb.sistema_perguntas.model.Resultado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResultadoRepository extends JpaRepository<Resultado, Long> {
    
    // Resultados por usuário
    List<Resultado> findByUsuarioOrderByDataTentativaDesc(UsuarioEntity usuario);
    
    // Resultados por usuário e corrida
    List<Resultado> findByUsuarioAndCorridaOrderByDataTentativaDesc(UsuarioEntity usuario, Corrida corrida);
    
    // Top 10 em uma corrida específica
    @Query("SELECT r FROM Resultado r WHERE r.corrida = :corrida AND r.passou = true ORDER BY r.pontuacao DESC, r.tempoDispendido ASC LIMIT 10")
    List<Resultado> findTop10ByCorrida(@Param("corrida") Corrida corrida);
    
    // Ranking global (todos os usuários, todas as corridas)
    @Query("SELECT r FROM Resultado r WHERE r.passou = true GROUP BY r.usuario ORDER BY SUM(r.pontuacao) DESC LIMIT 20")
    List<Resultado> findRankingGlobal();
    
    // Melhor resultado do usuário em uma corrida
    @Query("SELECT r FROM Resultado r WHERE r.usuario = :usuario AND r.corrida = :corrida ORDER BY r.pontuacao DESC, r.dataTentativa DESC LIMIT 1")
    Resultado findMelhorResultado(@Param("usuario") UsuarioEntity usuario, @Param("corrida") Corrida corrida);
}
