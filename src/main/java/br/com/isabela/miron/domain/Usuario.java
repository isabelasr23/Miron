package br.com.isabela.miron.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.ArrayList;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Usuario {
    private Long id;
    private String nomeUsuario;
    private String email;
    private String senha;
    private String nome;
    private Integer idade;
    private Double peso;
    private Double altura;
    private String nivelTreino;
    private String frequenciaSemanal;
    private List<Treino> treinos = new ArrayList<>();
    private List<String> diasConcluidos = new ArrayList<>();
}
