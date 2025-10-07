package com.example.demo.controller;

import com.example.demo.model.Tarefa;
import com.example.demo.repository.TarefaRepository;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
// *******************************************************************
// RETORNE o mapeamento da CLASSE, mas vamos usar a URL /tarefas-api
// SEM A BARRA FINAL AQUI. Isso é mais limpo.
// *******************************************************************
@RequestMapping("/tarefas-api") 
public class TarefaController {
    
    @Autowired
    private TarefaRepository tarefaRepository;

    // 1. POST /tarefas-api/ - Criar Tarefa (Status 201 Created) [cite: 44]
    @PostMapping("/")
    public ResponseEntity<Tarefa> criarTarefa(@Valid @RequestBody Tarefa tarefa) {
        // @Valid garante que as regras de prioridade/descrição do modelo sejam checadas [cite: 82, 83]
        tarefa.setConcluida(false); // Regra: Tarefa nasce como não concluída [cite: 36]
        Tarefa novaTarefa = tarefaRepository.save(tarefa);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaTarefa);
    }

    // 2. GET /tarefas-api/ - Listar Todas ou Filtrar por Descrição [cite: 44]
    @GetMapping("/")
    public ResponseEntity<List<Tarefa>> listarTarefas(
            @RequestParam(required = false) String descricao) { // Filtro opcional [cite: 44]
        
        List<Tarefa> tarefas;
        
        if (descricao != null && !descricao.isEmpty()) {
            tarefas = tarefaRepository.findByDescricaoContainingIgnoreCase(descricao);
        } else {
            tarefas = tarefaRepository.findAll();
        }
        
        if (tarefas.isEmpty()) {
            return ResponseEntity.noContent().build(); // Retorna 204 No Content se vazio [cite: 51]
        }
        return ResponseEntity.ok(tarefas);
    }
    
    // 3. GET /tarefas-api/{id} - Obter por ID
    // ROTEAR para /tarefas-api/obter/{id} para evitar conflito com a rota acima
    @GetMapping("/obter/{id}") // ROTEAR AGORA PARA /tarefas-api/obter/{id}
    public ResponseEntity<Tarefa> obterPorId(@PathVariable Long id) { // [cite: 46]
        return tarefaRepository.findById(id)
                     .map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build()); // Retorna 404 se não existir [cite: 52]
    }
    
    // 4. GET /tarefas-api/pendentes - Listar Não Concluídas [cite: 58, 60, 62]
    @GetMapping("/pendentes")
    public List<Tarefa> listarPendentes() {
        return tarefaRepository.findByConcluida(false);
    }

    // 5. PUT /tarefas-api/{id} - Atualizar Tarefa Completa [cite: 47, 53, 54]
    // ROTEAR para /tarefas-api/obter/{id}
    @PutMapping("/obter/{id}")
    public ResponseEntity<Tarefa> atualizarTarefa(@PathVariable Long id, @Valid @RequestBody Tarefa tarefaDetalhes) {
        
        return tarefaRepository.findById(id).map(tarefaExistente -> {
            // Atualiza todos os campos
            tarefaExistente.setDescricao(tarefaDetalhes.getDescricao());
            tarefaExistente.setPrioridade(tarefaDetalhes.getPrioridade());
            tarefaExistente.setConcluida(tarefaDetalhes.isConcluida());
            
            Tarefa atualizada = tarefaRepository.save(tarefaExistente);
            return ResponseEntity.ok(atualizada); // Retorna 200 OK [cite: 54]
        }).orElse(ResponseEntity.notFound().build());
    }
    
    // 6. PATCH /tarefas-api/{id}/concluir - Marcar como Concluída [cite: 63, 65, 66]
    // ROTEAR para /tarefas-api/obter/{id}/concluir
    @PatchMapping("/obter/{id}/concluir")
    public ResponseEntity<Tarefa> concluirTarefa(@PathVariable Long id) {
        
        return tarefaRepository.findById(id).map(tarefaExistente -> {
            tarefaExistente.setConcluida(true); // Altera apenas 'concluida' para true
            
            Tarefa atualizada = tarefaRepository.save(tarefaExistente);
            return ResponseEntity.ok(atualizada); // Retorna 200 OK [cite: 66]
        }).orElse(ResponseEntity.notFound().build());
    }
    
    // 7. DELETE /tarefas-api/{id} - Deletar Tarefa [cite: 49, 55]
    // ROTEAR para /tarefas-api/obter/{id}
    @DeleteMapping("/obter/{id}")
    public ResponseEntity<Void> deletarTarefa(@PathVariable Long id) {
        
        if (tarefaRepository.existsById(id)) {
            tarefaRepository.deleteById(id);
            return ResponseEntity.noContent().build(); // Retorna 204 No Content [cite: 55]
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}