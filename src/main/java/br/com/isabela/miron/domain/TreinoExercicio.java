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
@Table(name = "treino_exercicio")
public class TreinoExercicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "treino_id", nullable = false)
    private Treino treino;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exercicio_id", nullable = false)
    private ExercicioCatalogo exercicio;

    @Column(nullable = false)
    private Integer series;

    @Column(nullable = false)
    private Integer repeticoes;

    @Column(nullable = false)
    private boolean aquecimento = false;

    @Column(nullable = false)
    private Integer ordem = 0;

    public TreinoExercicio(Long id, ExercicioCatalogo exercicio, Integer series, Integer repeticoes, boolean aquecimento) {
        this.id = id;
        this.exercicio = exercicio;
        this.series = series;
        this.repeticoes = repeticoes;
        this.aquecimento = aquecimento;
    }
}
