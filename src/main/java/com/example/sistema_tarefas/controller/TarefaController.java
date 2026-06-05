package com.example.sistema_tarefas.controller;

import com.example.sistema_tarefas.service.TarefaService;
import com.example.sistema_tarefas.dto.TarefaDTO;
import com.example.sistema_tarefas.model.Tarefa;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    private final TarefaService service;

    public TarefaController(TarefaService service) {
        this.service = service;
    }

    @PostMapping
    public Tarefa criartarefa(@RequestBody TarefaDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping
    public List<Tarefa> listarTarefas() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Tarefa buscarTarefPorId(@PathVariable Long id) {
        return service.buscarPorID(id);
    }

    @PutMapping("/{id}")
    public Tarefa atualizarTarefaPorId(@PathVariable Long id, @RequestBody Tarefa tarefaNova) {
        return  service.atualizar(id, tarefaNova);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletarPorId(@PathVariable Long id) {
        service.deletar(id);

        return ResponseEntity.ok("Tarefa deletada com sucesso!");
    }
}
