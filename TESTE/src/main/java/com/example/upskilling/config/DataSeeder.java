package com.example.upskilling.config;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.example.upskilling.repository.UsuarioRepository;
import com.example.upskilling.repository.CompetenciaRepository;
import com.example.upskilling.repository.TrilhaRepository;
import com.example.upskilling.model.Usuario;
import com.example.upskilling.model.Competencia;
import com.example.upskilling.model.Trilha;
import java.time.LocalDate;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.Set;
@Component
public class DataSeeder implements CommandLineRunner {
    private final UsuarioRepository ur; private final CompetenciaRepository cr; private final TrilhaRepository tr; private final PasswordEncoder encoder;
    public DataSeeder(UsuarioRepository ur, CompetenciaRepository cr, TrilhaRepository tr, PasswordEncoder encoder){ this.ur=ur; this.cr=cr; this.tr=tr; this.encoder=encoder; }
    @Override public void run(String... args) throws Exception {
        if(ur.count()>0) return;
        Usuario u1 = new Usuario("Maria Silva","maria@example.com", encoder.encode("senha123")); u1.setAreaAtuacao("TI"); u1.setNivelCarreira("Em transição"); u1.setDataCadastro(LocalDate.now()); ur.save(u1);
        Usuario u2 = new Usuario("João Pereira","joao@example.com", encoder.encode("senha123")); u2.setAreaAtuacao("RH"); u2.setNivelCarreira("Pleno"); u2.setDataCadastro(LocalDate.now()); ur.save(u2);
        Competencia c1 = new Competencia(); c1.setNome("Inteligência Artificial"); c1.setCategoria("Tecnologia"); c1.setDescricao("IA básica"); cr.save(c1);
        Competencia c2 = new Competencia(); c2.setNome("Empatia"); c2.setCategoria("Humana"); c2.setDescricao("Soft skill"); cr.save(c2);
        Trilha t1 = new Trilha(); t1.setNome("Fundamentos de IA"); t1.setDescricao("Introdução"); t1.setNivel("INICIANTE"); t1.setCargaHoraria(40); t1.setFocoPrincipal("IA"); t1.setCompetencias(Set.of(c1)); tr.save(t1);
        Trilha t2 = new Trilha(); t2.setNome("Comunicação"); t2.setDescricao("Comunicação e empatia"); t2.setNivel("INICIANTE"); t2.setCargaHoraria(20); t2.setFocoPrincipal("Soft Skills"); t2.setCompetencias(Set.of(c2)); tr.save(t2);
    }
}
