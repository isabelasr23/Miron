package br.com.isabela.miron.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 80)
    private String nomeUsuario;

    @Column(nullable = false, unique = true, length = 160)
    private String email;

    @Column(nullable = false, length = 120)
    private String senha;

    @Column(nullable = false, length = 120)
    private String nome;

    private Integer idade;
    private BigDecimal peso;
    private BigDecimal altura;

    @Column(length = 60)
    private String nivelTreino;

    @Column(length = 20)
    private String frequenciaSemanal;

    @Column(nullable = false)
    private LocalDateTime criadoEm = LocalDateTime.now();

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("criadoEm ASC")
    private List<Treino> treinos = new ArrayList<>();

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<DiaConcluido> dias = new LinkedHashSet<>();

    public void adicionarTreino(Treino treino) {
        treino.setUsuario(this);
        treinos.add(treino);
    }

    public List<String> getDiasConcluidos() {
        return dias.stream()
                .map(DiaConcluido::getData)
                .map(Usuario::codigoDia)
                .toList();
    }

    public void marcarDiaConcluido(LocalDate data, Treino treino) {
        DiaConcluido diaConcluido = new DiaConcluido();
        diaConcluido.setUsuario(this);
        diaConcluido.setData(data);
        diaConcluido.setTreino(treino);
        dias.add(diaConcluido);
    }

    private static String codigoDia(LocalDate data) {
        DayOfWeek dia = data.getDayOfWeek();
        return switch (dia) {
            case SUNDAY -> "D";
            case MONDAY -> "S";
            case TUESDAY -> "T";
            case WEDNESDAY -> "Q";
            case THURSDAY -> "Q2";
            case FRIDAY -> "S2";
            case SATURDAY -> "S3";
        };
    }
}
