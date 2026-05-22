package com.projetotalles.repository;

import com.projetotalles.config.DatabaseConfig;
import com.projetotalles.model.Pedido;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoRepository {

    public void salvar(Pedido p) {
        String sql = "INSERT INTO pedidos (descricao, valor, data_pedido, cliente_id) VALUES (?,?,?,?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getDescricao());
            ps.setDouble(2, p.getValor());
            ps.setDate(3, Date.valueOf(p.getDataPedido()));
            ps.setInt(4, p.getClienteId());
            ps.executeUpdate();
            System.out.println("Pedido salvo com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao salvar pedido: " + e.getMessage());
        }
    }

    public List<Pedido> listarTodos() {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT * FROM pedidos";

        try (Connection conn = DatabaseConfig.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Pedido p = new Pedido(
                        rs.getInt("id"),
                        rs.getString("descricao"),
                        rs.getDouble("valor"),
                        rs.getDate("data_pedido").toLocalDate(),
                        rs.getInt("cliente_id")
                );
                lista.add(p);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar pedidos: " + e.getMessage());
        }
        return lista;
    }

    public Pedido buscarPorId(int id) {
        String sql = "SELECT * FROM pedidos WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Pedido(
                        rs.getInt("id"),
                        rs.getString("descricao"),
                        rs.getDouble("valor"),
                        rs.getDate("data_pedido").toLocalDate(),
                        rs.getInt("cliente_id")
                );
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar pedido: " + e.getMessage());
        }
        return null;
    }

    public void atualizar(Pedido p) {
        String sql = "UPDATE pedidos SET descricao=?, valor=?, data_pedido=?, cliente_id=? WHERE id=?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getDescricao());
            ps.setDouble(2, p.getValor());
            ps.setDate(3, Date.valueOf(p.getDataPedido()));
            ps.setInt(4, p.getClienteId());
            ps.setInt(5, p.getId());
            ps.executeUpdate();
            System.out.println("Pedido atualizado!");

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar pedido: " + e.getMessage());
        }
    }

    public void deletar(int id) {
        String sql = "DELETE FROM pedidos WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Pedido removido!");

        } catch (SQLException e) {
            System.out.println("Erro ao deletar pedido: " + e.getMessage());
        }
    }
}
