package com.example.sistema_tarefas.controller;

import com.example.sistema_tarefas.service.UsuarioService;
import com.example.sistema_tarefas.model.Usuario;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping
    public Usuario criarUsuario(@RequestBody Usuario usuario) {
        return service.salvar(usuario);
    }

    @GetMapping
    public List<Usuario> listarUsuarios() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Usuario buscarUsuarioPorId(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PutMapping("/{id}")
    public Usuario atualizarUsuarioPorId(@PathVariable Long id, @RequestBody Usuario usuarioNovo) {
        return service.atualizar(id, usuarioNovo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletarPorId(@PathVariable Long id) {
        service.deletar(id);

        return ResponseEntity.ok("Usuário deletado com sucesso!");
    }
}
