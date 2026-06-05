package com.example.sistema_tarefas.service;

import com.example.sistema_tarefas.repository.UsuarioRepository;
import com.example.sistema_tarefas.model.Usuario;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario salvar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    public Usuario buscar(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Usuário não existente com este ID!"));
    }

    public Usuario atualizar(Long id, Usuario usuarioNovo) {
        Usuario usuarioExistente = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nenhum usuário existente com este ID"));

        usuarioExistente.setNome(usuarioNovo.getNome());
        usuarioExistente.setEmail(usuarioNovo.getEmail());

        return usuarioRepository.save(usuarioExistente);
    }

    public void deletar(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Usuário não encontrado!"));

        if (!usuario.getTarefas().isEmpty()) {
            throw  new RuntimeException(
                    "Este usuário possui tarefas cadastradas e não pode ser removido.");
        }

        usuarioRepository.deleteById(id);
    }


}
