package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tarefa")
public class Tarefa {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "A descrição não pode ser vazia.")
    @Size(max = 100, message = "A descrição deve ter no máximo 100 caracteres.")
    @Column(nullable = false, length = 100)
    private String descricao;

    @Column(nullable = false)
    private boolean concluida = false; // Valor padrão false

    @NotNull(message = "A prioridade é obrigatória.")
    @Min(value = 1, message = "A prioridade mínima é 1.")
    @Max(value = 5, message = "A prioridade máxima é 5.")
    @Column(nullable = false)
    private int prioridade;

    // Construtores
    public Tarefa() {}
    
    public Tarefa(String descricao, int prioridade) {
        this.descricao = descricao;
        this.prioridade = prioridade;
    }

    // Getters e Setters (Necessários pelo JPA)
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    
    public boolean isConcluida() { return concluida; }
    public void setConcluida(boolean concluida) { this.concluida = concluida; }
    
    public int getPrioridade() { return prioridade; }
    public void setPrioridade(int prioridade) { this.prioridade = prioridade; }
}