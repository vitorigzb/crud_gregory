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
import model.bean.Viagem;
/**
 *
 * @author macbookpro
 */
public class ViagemDAO {

    public void create(Viagem v) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "INSERT INTO viagens(origem, destino, data_saida, preco, id_transporte, id_motorista) VALUES (?,?,?,?,?,?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, v.getOrigem());
            stmt.setString(2, v.getDestino());
            stmt.setDate(3, new java.sql.Date(v.getData_saida().getTime()));
            stmt.setDouble(4, v.getPreco());
            stmt.setInt(5, v.getId_transporte());
            stmt.setInt(6, v.getId_motorista());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Viagem cadastrada com sucesso!");
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Viagem. Erro: " + ex.getMessage());
        } 
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public ArrayList<Viagem> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Viagem> listaViagens = new ArrayList();

        try {
            String query = "SELECT * FROM viagens";
            stmt = con.prepareStatement(query);
            rs = stmt.executeQuery();

            while (rs.next()) {
                Viagem v = new Viagem();
                v.setId_viagem(rs.getInt("id_viagem"));
                v.setOrigem(rs.getString("origem"));
                v.setDestino(rs.getString("destino"));
                v.setData_saida(rs.getDate("data_saida"));
                v.setPreco(rs.getDouble("preco"));
                v.setId_transporte(rs.getInt("id_transporte"));
                v.setId_motorista(rs.getInt("id_motorista"));

                listaViagens.add(v);
            }

            return listaViagens;
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Viagens. Erro: " + ex.getMessage());
        } 
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    public Viagem read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            String query = "SELECT * FROM viagens WHERE id_viagem = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();

            if (rs.next()) {
                Viagem v = new Viagem();
                v.setId_viagem(rs.getInt("id_viagem"));
                v.setOrigem(rs.getString("origem"));
                v.setDestino(rs.getString("destino"));
                v.setData_saida(rs.getDate("data_saida"));
                v.setPreco(rs.getDouble("preco"));
                v.setId_transporte(rs.getInt("id_transporte"));
                v.setId_motorista(rs.getInt("id_motorista"));

                return v;
            }
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Viagem. Erro: " + ex.getMessage());
        } 
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    public void update(Viagem v) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "UPDATE viagens SET origem = ?, destino = ?, data_saida = ?, preco = ?, id_transporte = ?, id_motorista = ? WHERE id_viagem = ?";
            stmt = con.prepareStatement(query);
            stmt.setString(1, v.getOrigem());
            stmt.setString(2, v.getDestino());
            stmt.setDate(3, new java.sql.Date(v.getData_saida().getTime()));
            stmt.setDouble(4, v.getPreco());
            stmt.setInt(5, v.getId_transporte());
            stmt.setInt(6, v.getId_motorista());
            stmt.setInt(7, v.getId_viagem());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Viagem editada com sucesso!");
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar Viagem. Erro: " + ex.getMessage());
        } 
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public void destroy(Viagem v) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "DELETE FROM viagens WHERE id_viagem = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, v.getId_viagem());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Viagem excluída com sucesso!");
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Viagem. Erro: " + ex.getMessage());
        } 
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}