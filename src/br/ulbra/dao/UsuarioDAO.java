package br.ulbra.dao;

import br.ulbra.model.Usuario;
import java.util.List;

public interface UsuarioDAO {

    void salvar(Usuario usuario);

    void atualizar(Usuario usuario);

    void excluir(long id);

    Usuario buscarPorId(long id);

    List<Usuario> listar();

    List<Usuario> listarTodos();
}