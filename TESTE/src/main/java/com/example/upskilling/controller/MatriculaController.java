package com.example.upskilling.controller;
import org.springframework.web.bind.annotation.*;
import com.example.upskilling.model.Matricula;
import com.example.upskilling.service.MatriculaService;
import java.util.List;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/matriculas")
public class MatriculaController {
    private final MatriculaService service;
    public MatriculaController(MatriculaService service){ this.service=service; }
    @GetMapping public List<Matricula> listar(){ return service.listar(); }
    @PostMapping public Matricula matricular(@Valid @RequestBody Matricula m){ return service.matricular(m); }
}
