package dao;

import database.ConexaoDB;
import model.Reserva;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReservaDAO {

	// Registrar Reserva em quarto
    public void salvar(Reserva reserva) {
        String sql = "INSERT INTO reservas (hospede_id, quarto_id, data_entrada, data_saida) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, reserva.getHospedeId());
            stmt.setInt(2, reserva.getQuartoId());
            stmt.setDate(3, reserva.getDataEntrada());
            stmt.setDate(4, reserva.getDataSaida());
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Atualizar Dados de uma reserva
    public void alterar(Reserva reserva) {
        String sql = "UPDATE reservas SET hospede_id=?, quarto_id=?, data_entrada=?, data_saida=? WHERE id=?";
        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, reserva.getHospedeId());
            stmt.setInt(2, reserva.getQuartoId());
            stmt.setDate(3, reserva.getDataEntrada());
            stmt.setDate(4, reserva.getDataSaida());
            stmt.setInt(5, reserva.getId());
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Excluir reserva por ID
    public void excluir(int id) {
        String sql = "DELETE FROM reservas WHERE id=?";
        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Retorno de todas as reservas já criadas
    public List<Reserva> consultar() {
        String sql = "SELECT * FROM reservas";
        List<Reserva> lista = new ArrayList<>();
        
        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Reserva r = new Reserva();
                r.setId(rs.getInt("id"));
                r.setHospedeId(rs.getInt("hospede_id"));
                r.setQuartoId(rs.getInt("quarto_id"));
                r.setDataEntrada(rs.getDate("data_entrada"));
                r.setDataSaida(rs.getDate("data_saida"));
                lista.add(r);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}