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

public class PessoasModel {

    public static void create(PessoasBean ub, Connection con) throws SQLException {
        PreparedStatement st;
        st = con.prepareStatement("INSERT INTO pessoas (nome, data_nascimento, biografia) VALUES (?,?,?)");
        st.setString(1, ub.getNome());
        st.setDate(2, ub.getData_nascimento());
        st.setString(3, ub.getBiografia());
        st.execute();
        st.close();
    }
    
    public static HashSet <PessoasBean> listAll(Connection con) throws SQLException {
        Statement st;
        HashSet <PessoasBean> list = new HashSet<>();
            st = con.createStatement();
            String sql = "SELECT id_pessoa, nome, data_nascimento, biografia FROM pessoas";
            ResultSet result = st.executeQuery(sql);
            while (result.next()) {
                list.add(new PessoasBean(result.getInt(1), result.getString(2), result.getDate(3), result.getString(4)));
        }
        return list;
    }

    public static void delete(int id_pessoa, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement("DELETE FROM pessoas WHERE id_pessoa = ?");
        st.setInt(1, id_pessoa);
        st.executeUpdate();
        st.close();
    }    
}
