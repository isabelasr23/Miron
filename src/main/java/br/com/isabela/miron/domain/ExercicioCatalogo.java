package br.com.isabela.miron.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "exercicio_catalogo")
public class ExercicioCatalogo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 140)
    private String nome;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    @Column(length = 80)
    private String grupoMuscular;

    @Column(columnDefinition = "TEXT")
    private String instrucoes;

    @Column(length = 500)
    private String fotoUrl;

    public ExercicioCatalogo(Long id, String nome, String grupoMuscular) {
        this.id = id;
        this.nome = nome;
        this.grupoMuscular = grupoMuscular;
    }
}
