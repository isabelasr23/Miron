package br.com.isabela.miron.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Treino {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    private Usuario usuario;

    @Column(nullable = false, length = 120)
    private String nome;

    @Column(length = 160)
    private String foco;

    @Column(nullable = false)
    private LocalDateTime criadoEm = LocalDateTime.now();

    @OneToMany(mappedBy = "treino", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("ordem ASC, id ASC")
    private List<TreinoExercicio> treinoExercicios = new ArrayList<>();

    public Treino(Long id, String nome, String foco, List<TreinoExercicio> treinoExercicios) {
        this.id = id;
        this.nome = nome;
        this.foco = foco;
        setTreinoExercicios(treinoExercicios);
    }

    public void setTreinoExercicios(List<TreinoExercicio> treinoExercicios) {
        this.treinoExercicios.clear();
        if (treinoExercicios == null) {
            return;
        }
        for (int i = 0; i < treinoExercicios.size(); i++) {
            TreinoExercicio te = treinoExercicios.get(i);
            te.setTreino(this);
            te.setOrdem(i);
            this.treinoExercicios.add(te);
        }
    }
}
