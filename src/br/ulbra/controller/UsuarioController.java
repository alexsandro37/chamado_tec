package br.ulbra.controller;

import br.ulbra.model.Usuario;
import br.ulbra.service.UsuarioService;
import java.util.List;

public class UsuarioController {

    private UsuarioService service;

   
    public UsuarioController() {
        this.service = new UsuarioService(); 
    }

    
    public void salvar(String nome, String email, String senha) {
        Usuario u = new Usuario();
        u.setNome(nome);
        u.setEmail(email);
        u.setSenha(senha);

        service.salvar(u);
    }

    public void editar(long id, String nome, String email, String senha) {
        Usuario u = new Usuario();
        u.setId_usuario(id);
        u.setNome(nome);
        u.setEmail(email);
        u.setSenha(senha);

        service.atualizar(u);
    }

    public void excluir(long id) {
        service.excluir(id);
    }

    public List<Usuario> listar() {
        return service.listar();
    }

    public void limparCampos() {
        System.out.println("Campos limpos!");
    }
}