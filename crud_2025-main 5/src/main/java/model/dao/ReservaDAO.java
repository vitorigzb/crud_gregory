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
import model.bean.Reserva;


/**
 *
 * @author gregory
 */
public class ReservaDAO {
    public void create(Reserva r) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "INSERT INTO reservas(id_viagem, id_passageiro, data_reserva) VALUES (?,?,?)";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, r.getId_viagem());
            stmt.setInt(2, r.getId_passageiro());
            stmt.setDate(3, new java.sql.Date(r.getData_reserva().getTime()));
                
            // Executar a query
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Reserva feita com sucesso!");            
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha a reservar. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public ArrayList<Reserva> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Reserva> listaReservas = new ArrayList();
        
        try {
            String query = "SELECT * FROM reservas";
            stmt = con.prepareStatement(query);
            
            rs = stmt.executeQuery();
            
            UsuarioDAO uDao = new UsuarioDAO(); 
            ViagemDAO vDao = new ViagemDAO();
            
            while(rs.next()) {              
                Reserva r = new Reserva();
                r.setId_reserva(rs.getInt("id_reserva"));
                r.setId_viagem(rs.getInt("id_viagem"));
                r.setId_passageiro(rs.getInt("id_passageiro"));
                r.setData_reserva(rs.getDate("data_reserva"));
                
                r.setPassageiro(uDao.read(r.getId_passageiro()));
                r.setViagem(vDao.read(r.getId_viagem()));

                
                listaReservas.add(r);
            }

            return listaReservas;
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Reservas. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }
    
    public Reserva read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String query = "SELECT * FROM reservas WHERE id_reserva = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            UsuarioDAO uDao = new UsuarioDAO(); 
            ViagemDAO vDao = new ViagemDAO();


            if(rs.next()) {
                Reserva r = new Reserva();
                r.setId_reserva(rs.getInt("id_reserva"));
                r.setId_viagem(rs.getInt("id_viagem"));
                r.setId_passageiro(rs.getInt("id_passageiro"));
                r.setData_reserva(rs.getDate("data_reserva"));

                r.setPassageiro(uDao.read(r.getId_passageiro()));
                r.setViagem(vDao.read(r.getId_viagem()));


                return r;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Reserva. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }
    
    public void update(Reserva r) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "UPDATE reservas "
                    + "SET id_viagem = ?, id_passageiro = ?, data_reserva = ? "
                    + "WHERE id_reserva = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, r.getId_viagem());
            stmt.setInt(2, r.getId_passageiro());
            stmt.setDate(3, new java.sql.Date(r.getData_reserva().getTime()));
            stmt.setInt(4, r.getId_reserva());
            
            // Executar a query
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Reserva editada com sucesso!");            
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar Reserva. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public void destroy(Reserva r) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "DELETE FROM reservas WHERE id_reserva = ?";
            stmt = con.prepareStatement(query);            
            stmt.setInt(1, r.getId_reserva());
            
            // Executar a query
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Reserva excluído com sucesso!");            
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Reserva. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}