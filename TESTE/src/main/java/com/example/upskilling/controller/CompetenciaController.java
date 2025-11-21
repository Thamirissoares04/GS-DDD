package com.example.upskilling.controller;
import org.springframework.web.bind.annotation.*;
import com.example.upskilling.model.Competencia;
import com.example.upskilling.service.CompetenciaService;
import java.util.List;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/competencias")
public class CompetenciaController {
    private final CompetenciaService service;
    public CompetenciaController(CompetenciaService service){ this.service=service; }
    @GetMapping public List<Competencia> listar(){ return service.listar(); }
    @PostMapping public Competencia criar(@Valid @RequestBody Competencia c){ return service.criar(c); }
}
