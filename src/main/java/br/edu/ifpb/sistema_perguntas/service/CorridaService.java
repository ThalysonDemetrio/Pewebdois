package br.edu.ifpb.sistema_perguntas.service;

import br.edu.ifpb.sistema_perguntas.model.Corrida;
import br.edu.ifpb.sistema_perguntas.repository.CorridaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CorridaService {
    
    @Autowired
    private CorridaRepository corridaRepository;
    
    public List<Corrida> listarTodas() {
        return corridaRepository.findAllByOrderByIdDesc();
    }
    
    public List<Corrida> listarAtivas() {
        return corridaRepository.findByAtivaTrue();
    }
    
    public Optional<Corrida> obterPorId(Long id) {
        return corridaRepository.findById(id);
    }
    
    public Corrida salvar(Corrida corrida) {
        return corridaRepository.save(corrida);
    }
    
    public Corrida atualizar(Long id, Corrida corridaAtualizada) {
        return corridaRepository.findById(id)
                .map(corrida -> {
                    corrida.setTitulo(corridaAtualizada.getTitulo());
                    corrida.setDescricao(corridaAtualizada.getDescricao());
                    corrida.setTotalPerguntas(corridaAtualizada.getTotalPerguntas());
                    corrida.setTempoLimite(corridaAtualizada.getTempoLimite());
                    corrida.setAtiva(corridaAtualizada.getAtiva());
                    return corridaRepository.save(corrida);
                })
                .orElseThrow(() -> new RuntimeException("Corrida não encontrada"));
    }
    
    public void deletar(Long id) {
        corridaRepository.deleteById(id);
    }
    
    public void ativar(Long id) {
        corridaRepository.findById(id).ifPresent(corrida -> {
            corrida.setAtiva(true);
            corridaRepository.save(corrida);
        });
    }
    
    public void desativar(Long id) {
        corridaRepository.findById(id).ifPresent(corrida -> {
            corrida.setAtiva(false);
            corridaRepository.save(corrida);
        });
    }
}
