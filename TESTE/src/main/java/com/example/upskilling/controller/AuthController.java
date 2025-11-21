package com.example.upskilling.controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.Authentication;
import com.example.upskilling.security.JwtUtil;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.example.upskilling.repository.UsuarioRepository;
import com.example.upskilling.model.Usuario;
@RestController @RequestMapping("/api/auth")
public class AuthController {
    private final AuthenticationManager authManager; private final JwtUtil jwtUtil; private final UsuarioRepository usuarioRepository; private final PasswordEncoder encoder;
    public AuthController(AuthenticationManager authManager, JwtUtil jwtUtil, UsuarioRepository usuarioRepository, PasswordEncoder encoder){ this.authManager = authManager; this.jwtUtil = jwtUtil; this.usuarioRepository = usuarioRepository; this.encoder = encoder; }
    @PostMapping("/login") public ResponseEntity<?> login(@RequestBody Map<String,String> body){
        String email = body.get("email"); String senha = body.get("senha");
        try{ Authentication auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(email, senha)); String token = jwtUtil.generateToken(email); return ResponseEntity.ok(Map.of("token", token)); }catch(AuthenticationException ex){ return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error","Credenciais inválidas")); }
    }
    @PostMapping("/register") public ResponseEntity<?> register(@RequestBody Map<String,String> body){
        String nome = body.get("nome"); String email = body.get("email"); String senha = body.get("senha");
        if(usuarioRepository.findByEmail(email).isPresent()) return ResponseEntity.badRequest().body(Map.of("error","email já cadastrado"));
        Usuario u = new Usuario(nome,email, encoder.encode(senha)); usuarioRepository.save(u); return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("msg","criado"));
    }
}
