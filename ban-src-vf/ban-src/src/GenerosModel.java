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

public class GenerosModel {

    public static void create(GenerosBean gb, Connection con) throws SQLException {
        PreparedStatement st;
        st = con.prepareStatement("INSERT INTO generos (nome) VALUES (?)");
        st.setString(1, gb.getNome());
        st.execute();
        st.close();
    }
    
    public static HashSet <GenerosBean> listAll(Connection con) throws SQLException {
        Statement st;
        HashSet <GenerosBean> list = new HashSet<>();
            st = con.createStatement();
            String sql = "SELECT id_genero, nome FROM generos";
            ResultSet result = st.executeQuery(sql);
            while (result.next()) {
                list.add(new GenerosBean(result.getInt(1), result.getString(2)));
        }
        return list;
    }
    
    public static void delete(int id_genero, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement("DELETE FROM generos WHERE id_genero = ?");
        st.setInt(1, id_genero);
        st.executeUpdate();
        st.close();
    }
    
}
