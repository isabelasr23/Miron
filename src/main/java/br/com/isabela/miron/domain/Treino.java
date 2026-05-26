package br.com.isabela.miron.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Treino {
    private Long id;
    private String nome;
    private String foco;
    private List<Exercicio> exercicios;
}
