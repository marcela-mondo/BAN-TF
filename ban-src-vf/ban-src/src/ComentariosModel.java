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

public class ComentariosModel {
    
    public static void create(ComentariosBean cb, Connection con) throws SQLException {
        PreparedStatement st;
        st = con.prepareStatement("INSERT INTO comentarios (id_avaliacao, id_usuario, texto, data_criacao) VALUES (?,?,?,?)");
        st.setInt(1, cb.getId_avaliacao());
        st.setInt(2, cb.getId_usuario());
        st.setString(3, cb.getTexto());
        st.setDate(4, cb.getData_criacao());
        st.execute();
        st.close();
    }
    
    
    public static HashSet <ComentariosBean> listAll(Connection con) throws SQLException {
        Statement st;
        HashSet <ComentariosBean>list = new HashSet<>();
            st = con.createStatement();
            String sql = "SELECT id_comentario, id_avaliacao, id_usuario, texto, data_criacao FROM comentarios";
            ResultSet result = st.executeQuery(sql);
            while (result.next()) {
                list.add(new ComentariosBean(result.getInt(1), result.getInt(2), result.getInt(3), result.getString(4), result.getDate(5)));
        }
        return list;
    }
    
    public static void delete(int id_comentario, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement("DELETE FROM comentarios WHERE id_comentario = ?");
        st.setInt(1, id_comentario);
        st.executeUpdate();
        st.close();
    }
}
