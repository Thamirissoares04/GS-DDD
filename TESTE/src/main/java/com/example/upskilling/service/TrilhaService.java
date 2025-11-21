package com.example.upskilling.service;
import org.springframework.stereotype.Service;
import com.example.upskilling.repository.TrilhaRepository;
import com.example.upskilling.model.Trilha;
import java.util.List;
@Service
public class TrilhaService {
    private final TrilhaRepository repo;
    public TrilhaService(TrilhaRepository repo){ this.repo=repo; }
    public List<Trilha> listar(){ return repo.findAll(); }
    public Trilha buscar(Long id){ return repo.findById(id).orElseThrow(() -> new RuntimeException("Trilha não encontrada")); }
    public Trilha criar(Trilha t){ return repo.save(t); }
    public Trilha atualizar(Long id, Trilha t){ Trilha e=buscar(id); e.setNome(t.getNome()); e.setDescricao(t.getDescricao()); e.setNivel(t.getNivel()); e.setCargaHoraria(t.getCargaHoraria()); e.setFocoPrincipal(t.getFocoPrincipal()); return repo.save(e); }
    public void remover(Long id){ repo.deleteById(id); }
}
