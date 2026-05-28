package br.com.isabela.miron.repository;

import br.com.isabela.miron.domain.Usuario;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    @EntityGraph(attributePaths = {"treinos", "dias"})
    Optional<Usuario> findByEmail(String email);

    @EntityGraph(attributePaths = {"treinos", "dias"})
    Optional<Usuario> findById(Long id);

    boolean existsByEmail(String email);

    boolean existsByNomeUsuario(String nomeUsuario);
}
