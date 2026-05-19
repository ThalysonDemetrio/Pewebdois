package br.edu.ifpb.sistema_perguntas.service;

import br.edu.ifpb.sistema_perguntas.model.Corrida;
import br.edu.ifpb.sistema_perguntas.model.Pergunta;
import br.edu.ifpb.sistema_perguntas.repository.PerguntaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PerguntaService {
    
    @Autowired
    private PerguntaRepository perguntaRepository;
    
    public List<Pergunta> listarPorCorrida(Corrida corrida) {
        return perguntaRepository.findByCorridaOrderByOrdem(corrida);
    }
    
    public Optional<Pergunta> obterPergunta(Corrida corrida, Integer ordem) {
        return perguntaRepository.findByCorridaAndOrdem(corrida, ordem);
    }
    
    public Integer contarPerguntas(Corrida corrida) {
        return perguntaRepository.countByCorrida(corrida);
    }
    
    public boolean validarResposta(Pergunta pergunta, String respostaSelecionada) {
        return pergunta.getRespostaCorreta().equalsIgnoreCase(respostaSelecionada);
    }
    
    public Pergunta salvar(Pergunta pergunta) {
        return perguntaRepository.save(pergunta);
    }
    
    public void deletar(Long id) {
        perguntaRepository.deleteById(id);
    }
}
