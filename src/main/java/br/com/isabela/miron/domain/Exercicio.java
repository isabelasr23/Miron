package br.com.isabela.miron.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Exercicio {
    private Long id;
    private String nome;
    private Integer series;
    private Integer repeticoes;
    private String grupoMuscular;
    private boolean aquecimento;
}
