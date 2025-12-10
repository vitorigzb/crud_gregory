/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Transporte;
/**
 *
 * @author macbookpro
 */
public class TransporteDAO {

    public void create(Transporte t) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "INSERT INTO transportes(tipo, capacidade, placa) VALUES (?,?,?)";
            stmt = con.prepareStatement(query);

            stmt.setString(1, t.getTipo());
            stmt.setInt(2, t.getCapacidade());
            stmt.setString(3, t.getPlaca());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Transporte cadastrado com sucesso!");
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar Transporte: " + ex.getMessage());
        } 
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public ArrayList<Transporte> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        ArrayList<Transporte> lista = new ArrayList();

        try {
            String query = "SELECT * FROM transportes";
            stmt = con.prepareStatement(query);
            rs = stmt.executeQuery();

            while (rs.next()) {
                Transporte t = new Transporte();
                t.setId_transporte(rs.getInt("id_transporte"));
                t.setTipo(rs.getString("tipo"));
                t.setCapacidade(rs.getInt("capacidade"));
                t.setPlaca(rs.getString("placa"));

                lista.add(t);
            }
            return lista;
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao listar Transportes: " + ex.getMessage());
        } 
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    public Transporte read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            String query = "SELECT * FROM transportes WHERE id_transporte = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);

            rs = stmt.executeQuery();

            if (rs.next()) {
                Transporte t = new Transporte();
                t.setId_transporte(rs.getInt("id_transporte"));
                t.setTipo(rs.getString("tipo"));
                t.setCapacidade(rs.getInt("capacidade"));
                t.setPlaca(rs.getString("placa"));

                return t;
            }
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar Transporte: " + ex.getMessage());
        } 
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    public void update(Transporte t) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "UPDATE transportes "
                    + "SET tipo = ?, capacidade = ?, placa = ? "
                    + "WHERE id_transporte = ?";

            stmt = con.prepareStatement(query);

            stmt.setString(1, t.getTipo());
            stmt.setInt(2, t.getCapacidade());
            stmt.setString(3, t.getPlaca());
            stmt.setInt(4, t.getId_transporte());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Transporte atualizado com sucesso!");
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar Transporte: " + ex.getMessage());
        } 
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public void destroy(Transporte t) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "DELETE FROM transportes WHERE id_transporte = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, t.getId_transporte());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Transporte excluído com sucesso!");
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir Transporte: " + ex.getMessage());
        } 
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
