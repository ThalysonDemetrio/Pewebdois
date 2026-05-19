package br.edu.ifpb.sistema_perguntas.service;

import br.edu.ifpb.sistema_perguntas.entity.UsuarioEntity;
import br.edu.ifpb.sistema_perguntas.model.User;
import br.edu.ifpb.sistema_perguntas.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public Optional<User> findByUsername(String username) {
        return usuarioRepository.findByUsername(username)
                .map(this::entityToUser);
    }
    
    public boolean authenticate(String username, String password) {
        return usuarioRepository.findByUsername(username)
                .map(usuario -> passwordEncoder.matches(password, usuario.getPassword()))
                .orElse(false);
    }
    
    public UsuarioEntity save(UsuarioEntity usuario) {
        // Sempre criptografa a senha antes de salvar
        if (usuario.getPassword() != null) {
            // Se ainda não começa com $2a$ (BCrypt), codifica
            if (!usuario.getPassword().startsWith("$2a$")) {
                String encoded = passwordEncoder.encode(usuario.getPassword());
                usuario.setPassword(encoded);
            }
        }
        return usuarioRepository.save(usuario);
    }
    
    // Método auxiliar para garantir criptografia
    public UsuarioEntity saveWithEncryption(String username, String senha, String nome, String email) {
        UsuarioEntity usuario = new UsuarioEntity();
        usuario.setUsername(username);
        usuario.setPassword(passwordEncoder.encode(senha)); // Codifica aqui!
        usuario.setNome(nome);
        usuario.setEmail(email);
        usuario.setAtivo(true);
        return usuarioRepository.save(usuario);
    }
    
    public Optional<UsuarioEntity> findUsuarioByUsername(String username) {
        return usuarioRepository.findByUsername(username);
    }
    
    public boolean existsByUsername(String username) {
        return usuarioRepository.existsByUsername(username);
    }
    
    // Converter Entity para DTO
    private User entityToUser(UsuarioEntity entity) {
        User user = new User();
        user.setUsername(entity.getUsername());
        user.setPassword(entity.getPassword());
        user.setName(entity.getNome());
        return user;
    }
}
