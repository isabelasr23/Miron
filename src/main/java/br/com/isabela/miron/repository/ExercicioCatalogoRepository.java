package br.com.isabela.miron.repository;

import br.com.isabela.miron.domain.ExercicioCatalogo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface

ExercicioCatalogoRepository extends JpaRepository<ExercicioCatalogo, Long> {
    Optional<ExercicioCatalogo> findByNomeIgnoreCase(String nome);
}
