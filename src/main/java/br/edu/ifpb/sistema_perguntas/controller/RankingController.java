package br.edu.ifpb.sistema_perguntas.controller;

import br.edu.ifpb.sistema_perguntas.entity.UsuarioEntity;
import br.edu.ifpb.sistema_perguntas.model.Corrida;
import br.edu.ifpb.sistema_perguntas.model.Resultado;
import br.edu.ifpb.sistema_perguntas.repository.UsuarioRepository;
import br.edu.ifpb.sistema_perguntas.service.CorridaService;
import br.edu.ifpb.sistema_perguntas.service.ResultadoService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/ranking")
public class RankingController {
    
    @Autowired
    private ResultadoService resultadoService;
    
    @Autowired
    private CorridaService corridaService;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    /**
     * Ranking global - Top 20 players
     */
    @GetMapping("/global")
    public String rankingGlobal(HttpSession session, Model model) {
        // Validar autenticação
        String username = (String) session.getAttribute("username");
        if (username == null) {
            return "redirect:/login";
        }
        
        // Buscar top 20
        List<Resultado> topPlayers = resultadoService.buscarRankingGlobal();
        
        model.addAttribute("topPlayers", topPlayers);
        model.addAttribute("titulo", "Ranking Global");
        model.addAttribute("descricao", "Os melhores jogadores de todo o sistema");
        
        return "ranking/global";
    }
    
    /**
     * Ranking de uma corrida específica
     */
    @GetMapping("/corrida/{corridaId}")
    public String rankingDaCorrida(@PathVariable Long corridaId,
                                   HttpSession session,
                                   Model model) {
        // Validar autenticação
        String username = (String) session.getAttribute("username");
        if (username == null) {
            return "redirect:/login";
        }
        
        // Buscar corrida
        Optional<Corrida> optCorrida = corridaService.obterPorId(corridaId);
        if (optCorrida.isEmpty()) {
            return "redirect:/corridas";
        }
        
        Corrida corrida = optCorrida.get();
        List<Resultado> topResultados = resultadoService.buscarTop10DaCorrida(corrida);
        
        model.addAttribute("topResultados", topResultados);
        model.addAttribute("corridaTitulo", corrida.getTitulo());
        model.addAttribute("corridaId", corridaId);
        model.addAttribute("titulo", "Top 10 - " + corrida.getTitulo());
        model.addAttribute("descricao", "Melhores pontuações nesta corrida");
        
        return "ranking/corrida";
    }
    
    /**
     * Histórico do usuário logado
     */
    @GetMapping("/meu-historico")
    public String meuHistorico(HttpSession session, Model model) {
        // Validar autenticação
        String username = (String) session.getAttribute("username");
        if (username == null) {
            return "redirect:/login";
        }
        
        // Buscar usuário
        Optional<UsuarioEntity> optUsuario = usuarioRepository.findByUsername(username);
        if (optUsuario.isEmpty()) {
            return "redirect:/login";
        }
        
        UsuarioEntity usuario = optUsuario.get();
        List<Resultado> historico = resultadoService.buscarPorUsuario(usuario);
        
        // Calcular estatísticas
        int totalTentativas = historico.size();
        int tentativasPassadas = (int) historico.stream().filter(Resultado::getPassou).count();
        double taxa = totalTentativas > 0 ? (tentativasPassadas * 100.0) / totalTentativas : 0;
        int pontosTotal = historico.stream().mapToInt(Resultado::getPontuacao).sum();
        
        model.addAttribute("historico", historico);
        model.addAttribute("totalTentativas", totalTentativas);
        model.addAttribute("tentativasPassadas", tentativasPassadas);
        model.addAttribute("taxaAprovacao", String.format("%.1f", taxa));
        model.addAttribute("pontosTotal", pontosTotal);
        model.addAttribute("nomeUsuario", usuario.getNome());
        
        return "ranking/meu-historico";
    }
    
    /**
     * Histórico de uma corrida específica (do usuário)
     */
    @GetMapping("/corrida/{corridaId}/meu-historico")
    public String meuHistoricoDaCorrida(@PathVariable Long corridaId,
                                       HttpSession session,
                                       Model model) {
        // Validar autenticação
        String username = (String) session.getAttribute("username");
        if (username == null) {
            return "redirect:/login";
        }
        
        // Buscar corrida
        Optional<Corrida> optCorrida = corridaService.obterPorId(corridaId);
        if (optCorrida.isEmpty()) {
            return "redirect:/corridas";
        }
        
        // Buscar usuário
        Optional<UsuarioEntity> optUsuario = usuarioRepository.findByUsername(username);
        if (optUsuario.isEmpty()) {
            return "redirect:/login";
        }
        
        Corrida corrida = optCorrida.get();
        UsuarioEntity usuario = optUsuario.get();
        List<Resultado> historico = resultadoService.buscarPorUsuarioECorrida(usuario, corrida);
        Resultado melhor = resultadoService.buscarMelhorResultado(usuario, corrida);
        
        model.addAttribute("historico", historico);
        model.addAttribute("melhorResultado", melhor);
        model.addAttribute("corridaTitulo", corrida.getTitulo());
        model.addAttribute("corridaId", corridaId);
        
        return "ranking/historico-corrida";
    }
}
