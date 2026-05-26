package br.com.isabela.miron.service;

import br.com.isabela.miron.domain.Usuario;
import br.com.isabela.miron.domain.Treino;
import br.com.isabela.miron.domain.Exercicio;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private List<Usuario> usuarios = new ArrayList<>();

    public UsuarioService() {
        Usuario carlos = new Usuario();
        carlos.setEmail("carlos@email.com");
        carlos.setSenha("123456");
        carlos.setNome("Carlos");

        carlos.setDiasConcluidos(Arrays.asList("D", "S", "Q"));
        
        // Exercícios do Treino A
        List<Exercicio> exerciciosA = new ArrayList<>();
        exerciciosA.add(new Exercicio(1L, "Mesa flexora", 4, 12, "Posterior", false));
        exerciciosA.add(new Exercicio(2L, "Stiff com barra", 3, 15, "Posterior", false));
        exerciciosA.add(new Exercicio(3L, "Cadeira Flexora", 4, 10, "Posterior", false));
        exerciciosA.add(new Exercicio(4L, "Stiff com Halteres", 3, 12, "Posterior", false));

        Treino treinoA = new Treino(1L, "Treino A", "Glúteos + Posterior", exerciciosA);
        Treino treinoB = new Treino(2L, "Treino B", "Costas + Bíceps + Core", new ArrayList<>());
        Treino treinoC = new Treino(3L, "Treino C", "Quadríceps + Glúteos", new ArrayList<>());
        Treino treinoD = new Treino(4L, "Treino D", "Peito + Ombros + Tríceps + Core", new ArrayList<>());
        
        carlos.getTreinos().addAll(Arrays.asList(treinoA, treinoB, treinoC, treinoD));
        
        usuarios.add(carlos);
    }

    public void salvar(Usuario usuario) {
        usuarios.add(usuario);
    }

    public Optional<Usuario> validarLogin(String email, String senha) {
        return usuarios.stream()
                .filter(u -> u.getEmail().equals(email) && u.getSenha().equals(senha))
                .findFirst();
    }
}
