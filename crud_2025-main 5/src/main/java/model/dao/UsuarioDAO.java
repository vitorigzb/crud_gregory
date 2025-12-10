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
import model.bean.Usuario;

/**
 *
 * @author macbookpro
 */
public class UsuarioDAO {

    public void create(Usuario u) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "INSERT INTO usuarios(nome, email, telefone, tipo) VALUES (?,?,?,?)";
            stmt = con.prepareStatement(query);

            stmt.setString(1, u.getNome());
            stmt.setString(2, u.getEmail());
            stmt.setString(3, u.getTelefone());
            stmt.setString(4, u.getTipo());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Usuário cadastrado com sucesso!");
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar Usuário. Erro: " + ex.getMessage());
        } 
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public ArrayList<Usuario> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Usuario> listaUsuarios = new ArrayList<>();

        try {
            String query = "SELECT * FROM usuarios";
            stmt = con.prepareStatement(query);
            rs = stmt.executeQuery();

            while (rs.next()) {
                Usuario u = new Usuario();

                u.setId_usuario(rs.getInt("id_usuario"));
                u.setNome(rs.getString("nome"));
                u.setEmail(rs.getString("email"));
                u.setTelefone(rs.getString("telefone"));
                u.setTipo(rs.getString("tipo"));

                listaUsuarios.add(u);
            }

            return listaUsuarios;
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar Usuários. Erro: " + ex.getMessage());
        } 
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    public Usuario read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            String query = "SELECT * FROM usuarios WHERE id_usuario = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);

            rs = stmt.executeQuery();

            if (rs.next()) {
                Usuario u = new Usuario();

                u.setId_usuario(rs.getInt("id_usuario"));
                u.setNome(rs.getString("nome"));
                u.setEmail(rs.getString("email"));
                u.setTelefone(rs.getString("telefone"));
                u.setTipo(rs.getString("tipo"));

                return u;
            }
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar Usuário. Erro: " + ex.getMessage());
        } 
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    public void update(Usuario u) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "UPDATE usuarios SET nome = ?, email = ?, telefone = ?, tipo = ? WHERE id_usuario = ?";
            stmt = con.prepareStatement(query);

            stmt.setString(1, u.getNome());
            stmt.setString(2, u.getEmail());
            stmt.setString(3, u.getTelefone());
            stmt.setString(4, u.getTipo());
            stmt.setInt(5, u.getId_usuario());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Usuário editado com sucesso!");
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao editar Usuário. Erro: " + ex.getMessage());
        } 
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public void destroy(Usuario u) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "DELETE FROM usuarios WHERE id_usuario = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, u.getId_usuario());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Usuário excluído com sucesso!");
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir Usuário. Erro: " + ex.getMessage());
        } 
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
