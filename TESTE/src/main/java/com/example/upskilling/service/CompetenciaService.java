package com.example.upskilling.service;
import org.springframework.stereotype.Service;
import com.example.upskilling.repository.CompetenciaRepository;
import com.example.upskilling.model.Competencia;
import java.util.List;
@Service
public class CompetenciaService {
    private final CompetenciaRepository repo;
    public CompetenciaService(CompetenciaRepository repo){ this.repo=repo; }
    public List<Competencia> listar(){ return repo.findAll(); }
    public Competencia criar(Competencia c){ return repo.save(c); }
}
