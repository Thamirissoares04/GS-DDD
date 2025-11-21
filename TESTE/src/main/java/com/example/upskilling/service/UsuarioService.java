package com.example.upskilling.service;
import org.springframework.stereotype.Service;
import com.example.upskilling.repository.UsuarioRepository;
import com.example.upskilling.model.Usuario;
import java.time.LocalDate;
import java.util.List;
@Service
public class UsuarioService {
    private final UsuarioRepository repo;
    public UsuarioService(UsuarioRepository repo){ this.repo=repo; }
    public List<Usuario> listar(){ return repo.findAll(); }
    public Usuario buscar(Long id){ return repo.findById(id).orElseThrow(() -> new RuntimeException("Usuario não encontrado")); }
    public Usuario criar(Usuario u){ u.setDataCadastro(LocalDate.now()); return repo.save(u); }
    public Usuario atualizar(Long id, Usuario u){ Usuario e=buscar(id); e.setNome(u.getNome()); e.setEmail(u.getEmail()); e.setAreaAtuacao(u.getAreaAtuacao()); e.setNivelCarreira(u.getNivelCarreira()); return repo.save(e); }
    public void remover(Long id){ repo.deleteById(id); }
}
