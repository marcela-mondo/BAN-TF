/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author marce
 */
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashSet;
//import java.util.logging.Level;
//import java.util.logging.Logger;

public class UsuariosModel {

    public static void create(UsuariosBean ub, Connection con) throws SQLException {
        PreparedStatement st;
        st = con.prepareStatement("INSERT INTO usuarios (email, username, nome_exibicao, biografia, data_cadastro) VALUES (?,?,?,?,?)");
        st.setString(1, ub.getEmail());
        st.setString(2, ub.getUsername());
        st.setString(3, ub.getNome_exibicao());
        st.setString(4, ub.getBiografia());
        st.setDate(5, ub.getData_cadastro());
        st.execute();
        st.close();
    }
    
    public static HashSet <UsuariosBean> listAll(Connection con) throws SQLException {
        Statement st;
        HashSet <UsuariosBean> list = new HashSet<>();
            st = con.createStatement();
            String sql = "SELECT id_usuario, email, username, nome_exibicao, biografia, data_cadastro FROM usuarios";
            ResultSet result = st.executeQuery(sql);
            while (result.next()) {
                list.add(new UsuariosBean(result.getInt(1), result.getString(2), result.getString(3),result.getString(4), result.getString(5), result.getDate(6)));
        }
        return list;
    }
    
    public static void delete(int id_usuario, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement("DELETE FROM usuarios WHERE id_usuario = ?");
        st.setInt(1, id_usuario);
        st.executeUpdate();
        st.close();
    }  
}
