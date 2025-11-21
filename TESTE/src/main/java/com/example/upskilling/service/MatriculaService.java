package com.example.upskilling.service;
import org.springframework.stereotype.Service;
import com.example.upskilling.repository.MatriculaRepository;
import com.example.upskilling.model.Matricula;
import java.time.LocalDate;
import java.util.List;
@Service
public class MatriculaService {
    private final MatriculaRepository repo;
    public MatriculaService(MatriculaRepository repo){ this.repo=repo; }
    public List<Matricula> listar(){ return repo.findAll(); }
    public Matricula matricular(Matricula m){ m.setDataInscricao(LocalDate.now()); m.setStatus("ATIVA"); return repo.save(m); }
}
