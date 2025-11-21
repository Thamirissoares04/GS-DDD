package com.example.upskilling.controller;
import org.springframework.web.bind.annotation.*;
import com.example.upskilling.model.Trilha;
import com.example.upskilling.service.TrilhaService;
import java.util.List;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/trilhas")
public class TrilhaController {
    private final TrilhaService service;
    public TrilhaController(TrilhaService service){ this.service=service; }
    @GetMapping public List<Trilha> listar(){ return service.listar(); }
    @GetMapping("/{id}") public Trilha buscar(@PathVariable Long id){ return service.buscar(id); }
    @PostMapping public Trilha criar(@Valid @RequestBody Trilha t){ return service.criar(t); }
    @PutMapping("/{id}") public Trilha atualizar(@PathVariable Long id, @Valid @RequestBody Trilha t){ return service.atualizar(id,t); }
    @DeleteMapping("/{id}") public void remover(@PathVariable Long id){ service.remover(id); }
}
