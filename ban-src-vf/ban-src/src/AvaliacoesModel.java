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

public class AvaliacoesModel {

    public static void create(AvaliacoesBean ab, Connection con) throws SQLException {
        PreparedStatement st;
        st = con.prepareStatement("INSERT INTO avaliacoes (id_usuario, id_filme, nota, texto_avaliacao, data_assistido) VALUES (?,?,?,?,?)");
        st.setInt(1, ab.getId_usuario());
        st.setInt(2, ab.getId_filme());
        st.setInt(3, ab.getNota());
        st.setString(4, ab.getTexto_avaliacao());
        st.setDate(5, ab.getData_assistido());
        st.execute();
        st.close();
    }
     
    public static HashSet <AvaliacoesBean> listAll(Connection con) throws SQLException {
        Statement st;
        HashSet <AvaliacoesBean>list = new HashSet<>();
            st = con.createStatement();
            String sql = "SELECT id_avaliacao, id_usuario, id_filme, nota, texto_avaliacao, data_assistido FROM avaliacoes";
            ResultSet result = st.executeQuery(sql);
            while (result.next()) {
                list.add(new AvaliacoesBean(result.getInt(1), result.getInt(2), result.getInt(3), result.getInt(4), result.getString(5), result.getDate(6)));
        }
        return list;
    }
    
    public static void delete(int id_avaliacao, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement("DELETE FROM avaliacoes WHERE id_avaliacao = ?");
        st.setInt(1, id_avaliacao);
        st.executeUpdate();
        st.close();
    }
    
    // consulta com JOIN: avaliacoes + usuarios + filmes
    public static java.util.ArrayList<String> listComFilmeEUsuario(Connection con) throws SQLException {
        java.util.ArrayList<String> list = new java.util.ArrayList<>();
        String sql = "SELECT a.id_avaliacao, u.username, f.titulo, a.nota, a.texto_avaliacao, a.data_assistido "
                   + "FROM avaliacoes a "
                   + "JOIN usuarios u ON u.id_usuario = a.id_usuario "
                   + "JOIN filmes f ON f.id_filme = a.id_filme "
                   + "ORDER BY a.id_avaliacao";
        Statement st = con.createStatement();
        ResultSet result = st.executeQuery(sql);
        while (result.next()) {
            list.add("Avaliação: " + result.getInt(1) + "\nUsuário: " + result.getString(2)
                   + "\nFilme: " + result.getString(3) + "\nNota: " + result.getInt(4)
                   + "\nTexto: " + result.getString(5) + "\nAssistido em: " + result.getDate(6) + "\n");
        }
        result.close();
        st.close();
        return list;
    }
    public static java.util.ArrayList<String> listResumo(Connection con) throws SQLException {
        java.util.ArrayList<String> list = new java.util.ArrayList<>();
        String sql = "SELECT a.id_avaliacao, u.username, f.titulo, a.nota, a.texto_avaliacao "
                   + "FROM avaliacoes a "
                   + "JOIN usuarios u ON u.id_usuario = a.id_usuario "
                   + "JOIN filmes f ON f.id_filme = a.id_filme "
                   + "ORDER BY a.id_avaliacao";
        Statement st = con.createStatement();
        ResultSet result = st.executeQuery(sql);
        while (result.next()) {
            list.add(result.getInt(1) + " - " + result.getString(2) + " avaliou \"" + result.getString(3)
                   + "\" com nota " + result.getInt(4) + ": " + result.getString(5));
        }
        result.close();
        st.close();
        return list;
    }
}
