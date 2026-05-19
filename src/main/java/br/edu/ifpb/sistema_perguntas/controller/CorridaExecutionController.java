package br.edu.ifpb.sistema_perguntas.controller;

import br.edu.ifpb.sistema_perguntas.entity.UsuarioEntity;
import br.edu.ifpb.sistema_perguntas.model.Corrida;
import br.edu.ifpb.sistema_perguntas.model.Pergunta;
import br.edu.ifpb.sistema_perguntas.repository.UsuarioRepository;
import br.edu.ifpb.sistema_perguntas.service.CorridaService;
import br.edu.ifpb.sistema_perguntas.service.PerguntaService;
import br.edu.ifpb.sistema_perguntas.service.ResultadoService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/corrida")
public class CorridaExecutionController {
    
    @Autowired
    private CorridaService corridaService;
    
    @Autowired
    private PerguntaService perguntaService;
    
    @Autowired
    private ResultadoService resultadoService;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    /**
     * Inicia uma corrida e carrega a primeira pergunta
     */
    @GetMapping("/jogar/{corridaId}")
    public String iniciarCorrida(@PathVariable Long corridaId, 
                                HttpSession session,
                                Model model) {
        // Verificar autenticação
        String username = (String) session.getAttribute("username");
        if (username == null) {
            return "redirect:/login";
        }
        
        // Carregar corrida
        Optional<Corrida> optCorrida = corridaService.obterPorId(corridaId);
        if (optCorrida.isEmpty()) {
            model.addAttribute("erro", "Corrida não encontrada");
            return "redirect:/corridas";
        }
        
        Corrida corrida = optCorrida.get();
        if (!corrida.getAtiva()) {
            model.addAttribute("erro", "Esta corrida não está ativa");
            return "redirect:/corridas";
        }
        
        // Inicializar sessão com dados da corrida
        session.setAttribute("corridaId", corridaId);
        session.setAttribute("corridaTitulo", corrida.getTitulo());
        session.setAttribute("tempoLimite", corrida.getTempoLimite());
        session.setAttribute("totalPerguntas", corrida.getTotalPerguntas());
        session.setAttribute("perguntaAtual", 1);
        session.setAttribute("pontuacao", 0);
        session.setAttribute("tempoInicio", System.currentTimeMillis());
        session.setAttribute("perguntasRespondidas", 0);
        
        // Redirecionar para primeira pergunta
        return "redirect:/corrida/pergunta/1";
    }
    
    /**
     * Exibe uma pergunta específica
     */
    @GetMapping("/pergunta/{numero}")
    public String exibirPergunta(@PathVariable Integer numero,
                               HttpSession session,
                               Model model) {
        // Validar autenticação
        String username = (String) session.getAttribute("username");
        if (username == null) {
            return "redirect:/login";
        }
        
        // Validar que há corrida em andamento
        Long corridaId = (Long) session.getAttribute("corridaId");
        if (corridaId == null) {
            return "redirect:/corridas";
        }
        
        // Validar número da pergunta
        Integer totalPerguntas = (Integer) session.getAttribute("totalPerguntas");
        if (numero < 1 || numero > totalPerguntas) {
            return "redirect:/corrida/resultados";
        }
        
        // Carregar corrida e pergunta
        Optional<Corrida> optCorrida = corridaService.obterPorId(corridaId);
        if (optCorrida.isEmpty()) {
            return "redirect:/corridas";
        }
        
        Optional<Pergunta> optPergunta = perguntaService.obterPergunta(optCorrida.get(), numero);
        if (optPergunta.isEmpty()) {
            return "redirect:/corrida/resultados";
        }
        
        Pergunta pergunta = optPergunta.get();
        
        // Verificar timeout
        Long tempoInicio = (Long) session.getAttribute("tempoInicio");
        Integer tempoLimite = (Integer) session.getAttribute("tempoLimite");
        long tempoDecorrido = (System.currentTimeMillis() - tempoInicio) / 1000;
        
        if (tempoDecorrido > tempoLimite) {
            session.removeAttribute("corridaId");
            model.addAttribute("mensagem", "⏱️ Tempo esgotado!");
            model.addAttribute("pontuacaoFinal", session.getAttribute("pontuacao"));
            model.addAttribute("perguntasAtingidas", session.getAttribute("perguntasRespondidas"));
            return "redirect:/corrida/resultados";
        }
        
        // Preparar dados para a view
        model.addAttribute("pergunta", pergunta);
        model.addAttribute("numero", numero);
        model.addAttribute("total", totalPerguntas);
        model.addAttribute("pontuacao", session.getAttribute("pontuacao"));
        model.addAttribute("tempoRestante", tempoLimite - tempoDecorrido);
        model.addAttribute("corridaTitulo", session.getAttribute("corridaTitulo"));
        
        // Calcular progresso
        int progressoPercentual = (numero * 100) / totalPerguntas;
        model.addAttribute("progresso", progressoPercentual);
        
        return "corridas/pergunta";
    }
    
    /**
     * Registra a resposta do usuário
     */
    @PostMapping("/responder")
    public String responderPergunta(@RequestParam Integer numeroPergunta,
                                   @RequestParam String respostaSelecionada,
                                   HttpSession session,
                                   Model model) {
        // Validar autenticação
        String username = (String) session.getAttribute("username");
        if (username == null) {
            return "redirect:/login";
        }
        
        Long corridaId = (Long) session.getAttribute("corridaId");
        if (corridaId == null) {
            return "redirect:/corridas";
        }
        
        // Carregar corrida e pergunta
        Optional<Corrida> optCorrida = corridaService.obterPorId(corridaId);
        if (optCorrida.isEmpty()) {
            return "redirect:/corridas";
        }
        
        Optional<Pergunta> optPergunta = perguntaService.obterPergunta(optCorrida.get(), numeroPergunta);
        if (optPergunta.isEmpty()) {
            return "redirect:/corrida/resultados";
        }
        
        Pergunta pergunta = optPergunta.get();
        Integer totalPerguntas = (Integer) session.getAttribute("totalPerguntas");
        Integer pontuacaoAtual = (Integer) session.getAttribute("pontuacao");
        Integer perguntasRespondidas = (Integer) session.getAttribute("perguntasRespondidas");
        
        // Validar resposta
        boolean acertou = perguntaService.validarResposta(pergunta, respostaSelecionada);
        if (acertou) {
            pontuacaoAtual += 10; // 10 pontos por resposta correta
            model.addAttribute("resultado", "✅ Resposta Correta!");
        } else {
            model.addAttribute("resultado", "❌ Resposta Incorreta. Correto: " + pergunta.getRespostaCorreta());
        }
        
        perguntasRespondidas++;
        session.setAttribute("pontuacao", pontuacaoAtual);
        session.setAttribute("perguntasRespondidas", perguntasRespondidas);
        
        // Verificar se é a última pergunta
        if (numeroPergunta >= totalPerguntas) {
            session.removeAttribute("corridaId");
            return "redirect:/corrida/resultados";
        } else {
            // Próxima pergunta
            model.addAttribute("proximaPergunta", numeroPergunta + 1);
            return "redirect:/corrida/pergunta/" + (numeroPergunta + 1);
        }
    }
    
    /**
     * Finaliza a corrida e exibe resultados
     */
    @GetMapping("/resultados")
    public String exibirResultados(HttpSession session, Model model) {
        // Validar autenticação
        String username = (String) session.getAttribute("username");
        if (username == null) {
            return "redirect:/login";
        }
        
        Integer pontuacao = (Integer) session.getAttribute("pontuacao");
        Integer perguntasRespondidas = (Integer) session.getAttribute("perguntasRespondidas");
        Integer totalPerguntas = (Integer) session.getAttribute("totalPerguntas");
        String corridaTitulo = (String) session.getAttribute("corridaTitulo");
        Long corridaId = (Long) session.getAttribute("corridaId");
        Long tempoInicio = (Long) session.getAttribute("tempoInicio");
        
        if (pontuacao == null) {
            return "redirect:/corridas";
        }
        
        // Calcular percentual
        int percentual = totalPerguntas > 0 ? (perguntasRespondidas * 100) / totalPerguntas : 0;
        String mensagem;
        
        if (percentual == 100) {
            mensagem = "🏆 Perfeito! Você acertou todas as perguntas!";
        } else if (percentual >= 80) {
            mensagem = "⭐ Excelente desempenho!";
        } else if (percentual >= 60) {
            mensagem = "👍 Bom trabalho! Continue praticando.";
        } else if (percentual >= 40) {
            mensagem = "📚 Você pode melhorar. Estude mais!";
        } else {
            mensagem = "💪 Tente novamente!";
        }
        
        // Salvar resultado no banco de dados
        try {
            Optional<UsuarioEntity> optUsuario = usuarioRepository.findByUsername(username);
            Optional<Corrida> optCorrida = corridaService.obterPorId(corridaId);
            
            if (optUsuario.isPresent() && optCorrida.isPresent()) {
                long tempoDispendido = (System.currentTimeMillis() - tempoInicio) / 1000;
                
                resultadoService.criar(
                    optUsuario.get(),
                    optCorrida.get(),
                    pontuacao,
                    perguntasRespondidas,
                    totalPerguntas,
                    tempoDispendido
                );
            }
        } catch (Exception e) {
            System.err.println("Erro ao salvar resultado: " + e.getMessage());
        }
        
        model.addAttribute("pontuacao", pontuacao);
        model.addAttribute("perguntasAcertadas", perguntasRespondidas);
        model.addAttribute("totalPerguntas", totalPerguntas);
        model.addAttribute("percentual", percentual);
        model.addAttribute("mensagem", mensagem);
        model.addAttribute("corridaTitulo", corridaTitulo);
        model.addAttribute("corridaId", corridaId);
        
        return "corridas/resultados";
    }
    
    /**
     * Abandonar corrida
     */
    @GetMapping("/abandonar")
    public String abandonarCorrida(HttpSession session) {
        Long corridaId = (Long) session.getAttribute("corridaId");
        
        if (corridaId != null) {
            session.removeAttribute("corridaId");
            session.removeAttribute("corridaTitulo");
            session.removeAttribute("tempoLimite");
            session.removeAttribute("totalPerguntas");
            session.removeAttribute("perguntaAtual");
            session.removeAttribute("pontuacao");
            session.removeAttribute("tempoInicio");
            session.removeAttribute("perguntasRespondidas");
        }
        
        return "redirect:/corridas";
    }
}
