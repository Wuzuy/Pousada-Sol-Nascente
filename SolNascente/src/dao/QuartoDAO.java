package dao;

import database.ConexaoDB;
import model.Quarto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class QuartoDAO {

	// Criação de Quarto
    public void salvar(Quarto quarto) {
        String sql = "INSERT INTO quartos (numero, tipo, valor_diaria, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, quarto.getNumero());
            stmt.setString(2, quarto.getTipo());
            stmt.setDouble(3, quarto.getValorDiaria());
            stmt.setString(4, quarto.getStatus());
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Atualiza os dados de um quarto existente
    public void alterar(Quarto quarto) {
        String sql = "UPDATE quartos SET numero=?, tipo=?, valor_diaria=?, status=? WHERE id=?";
        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, quarto.getNumero());
            stmt.setString(2, quarto.getTipo());
            stmt.setDouble(3, quarto.getValorDiaria());
            stmt.setString(4, quarto.getStatus());
            stmt.setInt(5, quarto.getId());
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Exclusão do Quarto por ID
    public void excluir(int id) {
        String sql = "DELETE FROM quartos WHERE id=?";
        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Consulta de Quartos
    public List<Quarto> consultar() {
        String sql = "SELECT * FROM quartos";
        List<Quarto> lista = new ArrayList<>();
        
        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Quarto q = new Quarto();
                q.setId(rs.getInt("id"));
                q.setNumero(rs.getInt("numero"));
                q.setTipo(rs.getString("tipo"));
                q.setValorDiaria(rs.getDouble("valor_diaria"));
                q.setStatus(rs.getString("status"));
                lista.add(q);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}