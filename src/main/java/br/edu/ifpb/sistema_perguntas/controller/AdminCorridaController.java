package br.edu.ifpb.sistema_perguntas.controller;

import br.edu.ifpb.sistema_perguntas.model.Corrida;
import br.edu.ifpb.sistema_perguntas.service.CorridaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/admin/corridas")
public class AdminCorridaController {
    
    @Autowired
    private CorridaService corridaService;
    
    // Listar todas as corridas (admin)
    @GetMapping
    public String listar(Model model) {
        List<Corrida> corridas = corridaService.listarTodas();
        model.addAttribute("corridas", corridas);
        return "admin/corridas/lista";
    }
    
    // Formulário de criação
    @GetMapping("/nova")
    public String novaForm(Model model) {
        model.addAttribute("corrida", new Corrida());
        return "admin/corridas/formulario";
    }
    
    // Salvar nova corrida
    @PostMapping
    public String salvar(@ModelAttribute Corrida corrida, RedirectAttributes redirectAttributes) {
        Corrida salva = corridaService.salvar(corrida);
        redirectAttributes.addFlashAttribute("sucesso", "Corrida criada com sucesso!");
        return "redirect:/admin/corridas";
    }
    
    // Formulário de edição
    @GetMapping("/{id}/editar")
    public String editarForm(@PathVariable Long id, Model model) {
        Corrida corrida = corridaService.obterPorId(id)
                .orElseThrow(() -> new RuntimeException("Corrida não encontrada"));
        model.addAttribute("corrida", corrida);
        model.addAttribute("edicao", true);
        return "admin/corridas/formulario";
    }
    
    // Atualizar corrida
    @PostMapping("/{id}")
    public String atualizar(@PathVariable Long id, @ModelAttribute Corrida corrida, RedirectAttributes redirectAttributes) {
        corridaService.atualizar(id, corrida);
        redirectAttributes.addFlashAttribute("sucesso", "Corrida atualizada com sucesso!");
        return "redirect:/admin/corridas";
    }
    
    // Deletar corrida
    @PostMapping("/{id}/deletar")
    public String deletar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        corridaService.deletar(id);
        redirectAttributes.addFlashAttribute("sucesso", "Corrida deletada com sucesso!");
        return "redirect:/admin/corridas";
    }
    
    // Ativar corrida
    @PostMapping("/{id}/ativar")
    public String ativar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        corridaService.ativar(id);
        redirectAttributes.addFlashAttribute("sucesso", "Corrida ativada!");
        return "redirect:/admin/corridas";
    }
    
    // Desativar corrida
    @PostMapping("/{id}/desativar")
    public String desativar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        corridaService.desativar(id);
        redirectAttributes.addFlashAttribute("sucesso", "Corrida desativada!");
        return "redirect:/admin/corridas";
    }
}
