package br.edu.ifpb.sistema_perguntas.controller;

import br.edu.ifpb.sistema_perguntas.entity.UsuarioEntity;
import br.edu.ifpb.sistema_perguntas.model.Corrida;
import br.edu.ifpb.sistema_perguntas.model.Pergunta;
import br.edu.ifpb.sistema_perguntas.model.Resultado;
import br.edu.ifpb.sistema_perguntas.repository.UsuarioRepository;
import br.edu.ifpb.sistema_perguntas.service.CorridaService;
import br.edu.ifpb.sistema_perguntas.service.PerguntaService;
import br.edu.ifpb.sistema_perguntas.service.ResultadoService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/admin/dashboard")
public class AdminDashboardController {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private CorridaService corridaService;
    
    @Autowired
    private PerguntaService perguntaService;
    
    @Autowired
    private ResultadoService resultadoService;
    
    /**
     * Dashboard principal do admin
     */
    @GetMapping
    public String dashboard(HttpSession session, Model model) {
        // Validar admin
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        
        // Estatísticas Globais
        List<UsuarioEntity> todosUsuarios = usuarioRepository.findAll();
        List<Corrida> todasCorridas = corridaService.listarTodas();
        
        int totalUsuarios = todosUsuarios.size();
        int totalCorridas = todasCorridas.size();
        int totalPerguntas = todasCorridas.stream()
            .mapToInt(Corrida::getTotalPerguntas)
            .sum();
        
        // Calcular atividade (usuários únicos que responderam corridas)
        int usuariosAtivos = todosUsuarios.size() > 0 ? todosUsuarios.size() - 1 : 0; // -1 admin
        
        model.addAttribute("totalUsuarios", totalUsuarios);
        model.addAttribute("totalCorridas", totalCorridas);
        model.addAttribute("totalPerguntas", totalPerguntas);
        model.addAttribute("usuariosAtivos", usuariosAtivos);
        
        return "admin/dashboard";
    }
    
    /**
     * Listagem de todos os usuários
     */
    @GetMapping("/usuarios")
    public String listarUsuarios(HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        
        List<UsuarioEntity> usuarios = usuarioRepository.findAll();
        
        model.addAttribute("usuarios", usuarios);
        model.addAttribute("totalUsuarios", usuarios.size());
        
        return "admin/usuarios";
    }
    
    /**
     * Gerenciar Perguntas
     */
    @GetMapping("/perguntas")
    public String gerenciarPerguntas(@RequestParam(required = false) Long corridaId,
                                     HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        
        List<Corrida> corridas = corridaService.listarTodas();
        List<Pergunta> perguntas;
        String corridaTitulo = "Todas as Corridas";
        
        if (corridaId != null) {
            Optional<Corrida> opt = corridaService.obterPorId(corridaId);
            if (opt.isPresent()) {
                Corrida corrida = opt.get();
                perguntas = perguntaService.listarPorCorrida(corrida);
                corridaTitulo = corrida.getTitulo();
                model.addAttribute("corridaSelecionada", corridaId);
            } else {
                perguntas = new ArrayList<>();
            }
        } else {
            perguntas = new ArrayList<>();
        }
        
        model.addAttribute("corridas", corridas);
        model.addAttribute("perguntas", perguntas);
        model.addAttribute("corridaTitulo", corridaTitulo);
        model.addAttribute("totalPerguntas", perguntas.size());
        
        return "admin/perguntas";
    }
    
    /**
     * Criar nova pergunta
     */
    @GetMapping("/perguntas/nova/{corridaId}")
    public String novaPergunta(@PathVariable Long corridaId,
                              HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        
        Optional<Corrida> opt = corridaService.obterPorId(corridaId);
        if (opt.isEmpty()) {
            return "redirect:/admin/dashboard/perguntas";
        }
        
        Corrida corrida = opt.get();
        model.addAttribute("corrida", corrida);
        
        return "admin/pergunta-form";
    }
    
    /**
     * Salvar pergunta (POST)
     */
    @PostMapping("/perguntas/salvar")
    public String salvarPergunta(@RequestParam Long corridaId,
                                @RequestParam Integer ordem,
                                @RequestParam String enunciado,
                                @RequestParam String opcaoA,
                                @RequestParam String opcaoB,
                                @RequestParam String opcaoC,
                                @RequestParam String opcaoD,
                                @RequestParam String respostaCorreta,
                                HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        
        Optional<Corrida> opt = corridaService.obterPorId(corridaId);
        if (opt.isEmpty()) {
            return "redirect:/admin/dashboard/perguntas";
        }
        
        try {
            Pergunta pergunta = new Pergunta();
            pergunta.setCorrida(opt.get());
            pergunta.setOrdem(ordem);
            pergunta.setEnunciado(enunciado);
            pergunta.setOpcaoA(opcaoA);
            pergunta.setOpcaoB(opcaoB);
            pergunta.setOpcaoC(opcaoC);
            pergunta.setOpcaoD(opcaoD);
            pergunta.setRespostaCorreta(respostaCorreta.toUpperCase());
            
            perguntaService.salvar(pergunta);
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return "redirect:/admin/dashboard/perguntas?corridaId=" + corridaId;
    }
    
    /**
     * Editar pergunta
     */
    @GetMapping("/perguntas/editar/{perguntaId}")
    public String editarPergunta(@PathVariable Long perguntaId,
                                HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        
        // Aqui você buscaria a pergunta por ID
        // Por enquanto, apenas redireciona
        return "redirect:/admin/dashboard/perguntas";
    }
    
    /**
     * Deletar pergunta
     */
    @PostMapping("/perguntas/deletar/{perguntaId}")
    public String deletarPergunta(@PathVariable Long perguntaId,
                                 HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        
        perguntaService.deletar(perguntaId);
        
        return "redirect:/admin/dashboard/perguntas";
    }
    
    /**
     * Relatórios de Desempenho
     */
    @GetMapping("/relatorios")
    public String relatorios(HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        
        List<Corrida> corridas = corridaService.listarTodas();
        
        // Estatísticas por corrida
        Map<String, Object> estatisticas = new LinkedHashMap<>();
        corridas.forEach(corrida -> {
            List<Resultado> resultados = resultadoService.buscarTop10DaCorrida(corrida);
            
            int totalTentativas = resultados.size();
            int totalPassados = (int) resultados.stream().filter(Resultado::getPassou).count();
            double taxaAprovacao = totalTentativas > 0 ? (totalPassados * 100.0) / totalTentativas : 0;
            int pontuacaoMedia = totalTentativas > 0 ? 
                resultados.stream().mapToInt(Resultado::getPontuacao).sum() / totalTentativas : 0;
            
            Map<String, Object> stats = new LinkedHashMap<>();
            stats.put("titulo", corrida.getTitulo());
            stats.put("tentativas", totalTentativas);
            stats.put("passou", totalPassados);
            stats.put("taxaAprovacao", String.format("%.1f", taxaAprovacao));
            stats.put("pontuacaoMedia", pontuacaoMedia);
            
            estatisticas.put(corrida.getId().toString(), stats);
        });
        
        model.addAttribute("estatisticas", estatisticas);
        model.addAttribute("corridas", corridas);
        
        return "admin/relatorios";
    }
    
    /**
     * Verificar se é admin (requer admin/admin123)
     */
    private boolean isAdmin(HttpSession session) {
        String username = (String) session.getAttribute("username");
        return "admin".equals(username);
    }
}
