package br.edu.ifpb.sistema_perguntas.repository;

import br.edu.ifpb.sistema_perguntas.model.Corrida;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CorridaRepository extends JpaRepository<Corrida, Long> {
    List<Corrida> findByAtivaTrue();
    List<Corrida> findAllByOrderByIdDesc();
    Optional<Corrida> findByTitulo(String titulo);
}
