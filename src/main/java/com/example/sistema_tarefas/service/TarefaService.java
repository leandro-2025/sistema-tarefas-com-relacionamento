package com.example.sistema_tarefas.service;

import com.example.sistema_tarefas.repository.TarefaRepository;
import com.example.sistema_tarefas.repository.UsuarioRepository;
import com.example.sistema_tarefas.model.Tarefa;
import com.example.sistema_tarefas.dto.TarefaDTO;
import com.example.sistema_tarefas.model.Usuario;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {

    private final TarefaRepository tarefaRepository;
    private final UsuarioRepository usuarioRepository;

    public TarefaService(TarefaRepository tarefaRepository, UsuarioRepository usuarioRepository) {
        this.tarefaRepository = tarefaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public Tarefa salvar(TarefaDTO dto){

        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new RuntimeException("Não existe um usuário com este ID!"));

        Tarefa tarefa = new Tarefa();
        tarefa.setTitulo(dto.getTitulo());
        tarefa.setDescricao(dto.getDescricao());
        tarefa.setUsuario(usuario);

        return tarefaRepository.save(tarefa);

    }

    public List<Tarefa> listar() {
        return tarefaRepository.findAll();
    }

    public Tarefa buscarPorID(Long id) {
        return  tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nenhuma Tarefa cadastrada com este ID!"));
    }

    public Tarefa atualizar(Long id, Tarefa tarefaNova) {
        Tarefa tarefaExistente = tarefaRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Nenhuma tarefa cadastrada com este ID!"));

        tarefaExistente.setDescricao(tarefaNova.getDescricao());
        tarefaExistente.setTitulo(tarefaNova.getTitulo());

        return tarefaRepository.save(tarefaExistente);
    }

    public void deletar(Long id) {
        tarefaRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Tarefa não encontrada!"));

        tarefaRepository.deleteById(id);
    }
}

