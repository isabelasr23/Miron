package br.com.isabela.miron.repository;

import br.com.isabela.miron.domain.Treino;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TreinoRepository extends JpaRepository<Treino, Long> {
    @EntityGraph(attributePaths = {"treinoExercicios", "treinoExercicios.exercicio"})
    Optional<Treino> findByIdAndUsuarioId(Long id, Long usuarioId);
}
