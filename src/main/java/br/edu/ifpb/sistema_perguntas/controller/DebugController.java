package br.edu.ifpb.sistema_perguntas.controller;

import br.edu.ifpb.sistema_perguntas.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class DebugController {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @GetMapping("/debug/usuarios")
    @ResponseBody
    public String debugUsuarios() {
        StringBuilder sb = new StringBuilder();
        sb.append("<h2>Usuários no Banco:</h2>");
        sb.append("<pre>");
        
        usuarioRepository.findAll().forEach(usuario -> {
            boolean matches = passwordEncoder.matches("admin123", usuario.getPassword());
            sb.append("Username: ").append(usuario.getUsername()).append("\n");
            sb.append("  Password Hash: ").append(usuario.getPassword()).append("\n");
            sb.append("  Teste 'admin123': ").append(matches ? "✓ OK" : "✗ FALHA").append("\n");
            sb.append("  Ativo: ").append(usuario.getAtivo()).append("\n\n");
        });
        
        sb.append("</pre>");
        return sb.toString();
    }
}
