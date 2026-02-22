package dao;

import database.ConexaoDB;
import model.Hospede;
import java.sql.Connection;	
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HospedeDAO {
    
    public void salvar(Hospede hospede) {
        String sql = "INSERT INTO hospedes (nome, cpf, telefone) VALUES (?, ?, ?)";
        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, hospede.getNome());
            stmt.setString(2, hospede.getCpf());
            stmt.setString(3, hospede.getTelefone());
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Atualizar Hospede
    public void alterar(Hospede hospede) {
        String sql = "UPDATE hospedes SET nome=?, cpf=?, telefone=? WHERE id=?";
        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, hospede.getNome());
            stmt.setString(2, hospede.getCpf());
            stmt.setString(3, hospede.getTelefone());
            stmt.setInt(4, hospede.getId());
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Excluir Hospede
    public void excluir(int id) {
        String sql = "DELETE FROM hospedes WHERE id=?";
        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Consultar Hospede
    public List<Hospede> consultar() {
        String sql = "SELECT * FROM hospedes";
        List<Hospede> lista = new ArrayList<>();
        
        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Hospede h = new Hospede();
                h.setId(rs.getInt("id"));
                h.setNome(rs.getString("nome"));
                h.setCpf(rs.getString("cpf"));
                h.setTelefone(rs.getString("telefone"));
                lista.add(h);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}