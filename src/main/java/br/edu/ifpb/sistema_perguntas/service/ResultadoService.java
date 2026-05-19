package br.edu.ifpb.sistema_perguntas.service;

import br.edu.ifpb.sistema_perguntas.entity.UsuarioEntity;
import br.edu.ifpb.sistema_perguntas.model.Corrida;
import br.edu.ifpb.sistema_perguntas.model.Resultado;
import br.edu.ifpb.sistema_perguntas.repository.ResultadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResultadoService {
    
    @Autowired
    private ResultadoRepository resultadoRepository;
    
    public Resultado salvar(Resultado resultado) {
        return resultadoRepository.save(resultado);
    }
    
    public List<Resultado> buscarPorUsuario(UsuarioEntity usuario) {
        return resultadoRepository.findByUsuarioOrderByDataTentativaDesc(usuario);
    }
    
    public List<Resultado> buscarPorUsuarioECorrida(UsuarioEntity usuario, Corrida corrida) {
        return resultadoRepository.findByUsuarioAndCorridaOrderByDataTentativaDesc(usuario, corrida);
    }
    
    public List<Resultado> buscarTop10DaCorrida(Corrida corrida) {
        return resultadoRepository.findTop10ByCorrida(corrida);
    }
    
    public List<Resultado> buscarRankingGlobal() {
        return resultadoRepository.findRankingGlobal();
    }
    
    public Resultado buscarMelhorResultado(UsuarioEntity usuario, Corrida corrida) {
        return resultadoRepository.findMelhorResultado(usuario, corrida);
    }
    
    public Resultado criar(UsuarioEntity usuario, Corrida corrida, Integer pontuacao, 
                          Integer perguntasRespondidas, Integer totalPerguntas, Long tempoDispendido) {
        int percentual = totalPerguntas > 0 ? (perguntasRespondidas * 100) / totalPerguntas : 0;
        boolean passou = percentual >= 60;
        
        Resultado resultado = new Resultado();
        resultado.setUsuario(usuario);
        resultado.setCorrida(corrida);
        resultado.setPontuacao(pontuacao);
        resultado.setPerguntasRespondidas(perguntasRespondidas);
        resultado.setTotalPerguntas(totalPerguntas);
        resultado.setPercentualAcerto(percentual);
        resultado.setPassou(passou);
        resultado.setTempoDispendido(tempoDispendido);
        
        return salvar(resultado);
    }
}
