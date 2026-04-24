package br.ulbra.dao;

import br.ulbra.model.Chamado;
import br.ulbra.dao.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ChamadoDAOImpl implements ChamadoDAO {

    @Override
    public void salvar(Chamado c) {
        String sql = "INSERT INTO chamado " +
                "(solicitante, sala, equipamento_tag, problema_relatado, diagnostico_tecnico, prioridade, status, data_abertura) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getSolicitante());
            stmt.setString(2, c.getSala());
            stmt.setString(3, c.getEquipamentoTag());
            stmt.setString(4, c.getProblemaRelatado());
            stmt.setString(5, c.getDiagnosticoTecnico());
            stmt.setString(6, c.getPrioridade());
            stmt.setString(7, c.getStatus());

            
            if (c.getDataAbertura() != null) {
                stmt.setTimestamp(8, new Timestamp(c.getDataAbertura().getTime()));
            } else {
                stmt.setTimestamp(8, null);
            }

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar: " + e.getMessage());
        }
    }

    @Override
    public List<Chamado> listar() {
        List<Chamado> lista = new ArrayList<>();
        String sql = "SELECT * FROM chamado";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Chamado c = new Chamado();

                c.setId(rs.getLong("id"));
                c.setSolicitante(rs.getString("solicitante"));
                c.setSala(rs.getString("sala"));
                c.setEquipamentoTag(rs.getString("equipamento_tag"));
                c.setProblemaRelatado(rs.getString("problema_relatado"));
                c.setDiagnosticoTecnico(rs.getString("diagnostico_tecnico"));
                c.setPrioridade(rs.getString("prioridade"));
                c.setStatus(rs.getString("status"));

         
                Timestamp ts = rs.getTimestamp("data_abertura");
                if (ts != null) {
                    c.setDataAbertura((Date) new java.util.Date(ts.getTime()));
                }

                lista.add(c);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar chamados: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public Chamado buscarPorId(Long id) {
        String sql = "SELECT * FROM chamado WHERE id = ?";
        Chamado c = null;

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                c = new Chamado();

                c.setId(rs.getLong("id"));
                c.setSolicitante(rs.getString("solicitante"));
                c.setSala(rs.getString("sala"));
                c.setEquipamentoTag(rs.getString("equipamento_tag"));
                c.setProblemaRelatado(rs.getString("problema_relatado"));
                c.setDiagnosticoTecnico(rs.getString("diagnostico_tecnico"));
                c.setPrioridade(rs.getString("prioridade"));
                c.setStatus(rs.getString("status"));

               
                Timestamp ts = rs.getTimestamp("data_abertura");
                if (ts != null) {
                    c.setDataAbertura((Date) new java.util.Date(ts.getTime()));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar: " + e.getMessage());
        }

        return c;
    }

    @Override
    public void atualizar(Chamado c) {
        String sql = "UPDATE chamado SET " +
                "solicitante=?, sala=?, equipamento_tag=?, problema_relatado=?, diagnostico_tecnico=?, prioridade=?, status=? " +
                "WHERE id=?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getSolicitante());
            stmt.setString(2, c.getSala());
            stmt.setString(3, c.getEquipamentoTag());
            stmt.setString(4, c.getProblemaRelatado());
            stmt.setString(5, c.getDiagnosticoTecnico());
            stmt.setString(6, c.getPrioridade());
            stmt.setString(7, c.getStatus());
            stmt.setLong(8, c.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar: " + e.getMessage());
        }
    }

    @Override
    public void excluir(Long id) {
        String sql = "DELETE FROM chamado WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir: " + e.getMessage());
        }
    }
}