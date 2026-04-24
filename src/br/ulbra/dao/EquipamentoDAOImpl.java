package br.ulbra.dao;

import br.ulbra.model.Equipamento;
import java.util.ArrayList;
import java.util.List;

public class EquipamentoDAOImpl implements EquipamentoDAO {

    private List<Equipamento> lista = new ArrayList<>();

    @Override
    public void salvar(Equipamento e) {
        lista.add(e);
    }

    @Override
    public void editar(Equipamento e) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId_equipamento() == e.getId_equipamento()) {
                lista.set(i, e);
                return;
            }
        }
    }

    @Override
    public void excluir(int id) {
        lista.removeIf(e -> e.getId_equipamento() == id);
    }

    @Override
    public List<Equipamento> listar() {
        return lista;
    }
}