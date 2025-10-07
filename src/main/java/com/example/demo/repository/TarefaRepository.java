package com.example.demo.repository;

import com.example.demo.model.Tarefa;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

    // Busca com filtro por descrição (Listar todas ou filtrar)
    List<Tarefa> findByDescricaoContainingIgnoreCase(String descricao);

    // Busca por status (Listar pendentes)
    List<Tarefa> findByConcluida(boolean concluida);
    
}