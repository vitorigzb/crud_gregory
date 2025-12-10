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
import model.bean.UsuarioViagem;
/**
 *
 * @author macbookpro
 */
public class UsuarioViagemDAO {

    public void create(UsuarioViagem uv) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "INSERT INTO usuario_viagem(id_usuario, id_viagem) VALUES (?, ?)";
            stmt = con.prepareStatement(query);

            stmt.setInt(1, uv.getId_usuario());
            stmt.setInt(2, uv.getId_viagem());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Usuário vinculado à viagem com sucesso!");
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao vincular Usuário à Viagem: " + ex.getMessage());
        } 
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public ArrayList<UsuarioViagem> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        ArrayList<UsuarioViagem> lista = new ArrayList<>();

        try {
            String query = "SELECT * FROM usuario_viagem";
            stmt = con.prepareStatement(query);
            rs = stmt.executeQuery();

            while (rs.next()) {
                UsuarioViagem uv = new UsuarioViagem();
                uv.setId_usuario(rs.getInt("id_usuario"));
                uv.setId_viagem(rs.getInt("id_viagem"));

                lista.add(uv);
            }
            return lista;
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao listar Usuário Viagem: " + ex.getMessage());
        } 
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    public UsuarioViagem read(int idUsuario, int idViagem) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            String query = "SELECT * FROM usuario_viagem WHERE id_usuario = ? AND id_viagem = ?";
            stmt = con.prepareStatement(query);

            stmt.setInt(1, idUsuario);
            stmt.setInt(2, idViagem);

            rs = stmt.executeQuery();

            if (rs.next()) {
                UsuarioViagem uv = new UsuarioViagem();
                uv.setId_usuario(rs.getInt("id_usuario"));
                uv.setId_viagem(rs.getInt("id_viagem"));

                return uv;
            }
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar Usuário Viagem: " + ex.getMessage());
        } 
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    public void destroy(UsuarioViagem uv) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "DELETE FROM usuario_viagem WHERE id_usuario = ? AND id_viagem = ?";
            stmt = con.prepareStatement(query);

            stmt.setInt(1, uv.getId_usuario());
            stmt.setInt(2, uv.getId_viagem());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Vínculo Usuário/Viagem excluído com sucesso!");
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir Usuário Viagem: " + ex.getMessage());
        } 
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
