package br.edu.ifpb.sistema_perguntas.controller;

import br.edu.ifpb.sistema_perguntas.model.Corrida;
import br.edu.ifpb.sistema_perguntas.service.CorridaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/corridas")
public class CorridaController {
    
    @Autowired
    private CorridaService corridaService;
    
    @GetMapping
    public String listar(Model model) {
        List<Corrida> corridas = corridaService.listarAtivas();
        model.addAttribute("corridas", corridas);
        return "corridas/lista";
    }
    
    @GetMapping("/{id}")
    public String detalhes(@PathVariable Long id, Model model) {
        Corrida corrida = corridaService.obterPorId(id)
                .orElseThrow(() -> new RuntimeException("Corrida não encontrada"));
        model.addAttribute("corrida", corrida);
        return "corridas/detalhes";
    }
    
    @GetMapping("/iniciar/{id}")
    public String iniciar(@PathVariable Long id, HttpSession session) {
        Corrida corrida = corridaService.obterPorId(id)
                .orElseThrow(() -> new RuntimeException("Corrida não encontrada"));
        
        session.setAttribute("corridaId", id);
        session.setAttribute("corridaTitulo", corrida.getTitulo());
        session.setAttribute("tempoLimite", corrida.getTempoLimite());
        session.setAttribute("totalPerguntas", corrida.getTotalPerguntas());
        session.setAttribute("inicioTempoMs", System.currentTimeMillis());
        
        return "redirect:/corrida/jogar";
    }
}
