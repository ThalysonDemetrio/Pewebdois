package br.edu.ifpb.sistema_perguntas.repository;

import br.edu.ifpb.sistema_perguntas.model.Corrida;
import br.edu.ifpb.sistema_perguntas.model.Pergunta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PerguntaRepository extends JpaRepository<Pergunta, Long> {
    List<Pergunta> findByCorridaOrderByOrdem(Corrida corrida);
    Optional<Pergunta> findByCorridaAndOrdem(Corrida corrida, Integer ordem);
    Integer countByCorrida(Corrida corrida);
}
