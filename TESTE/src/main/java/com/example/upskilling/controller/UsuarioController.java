package com.example.upskilling.controller;
import org.springframework.web.bind.annotation.*;
import com.example.upskilling.model.Usuario;
import com.example.upskilling.service.UsuarioService;
import java.util.List;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    private final UsuarioService service;
    public UsuarioController(UsuarioService service){ this.service = service; }
    @GetMapping public List<Usuario> listar(){ return service.listar(); }
    @GetMapping("/{id}") public Usuario buscar(@PathVariable Long id){ return service.buscar(id); }
    @PostMapping public Usuario criar(@Valid @RequestBody Usuario u){ return service.criar(u); }
    @PutMapping("/{id}") public Usuario atualizar(@PathVariable Long id, @Valid @RequestBody Usuario u){ return service.atualizar(id,u); }
    @DeleteMapping("/{id}") public void remover(@PathVariable Long id){ service.remover(id); }
}
