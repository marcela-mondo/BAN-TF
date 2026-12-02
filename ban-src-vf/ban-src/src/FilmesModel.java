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
import java.util.ArrayList; //Para a opcao de filmes mais longos

public class FilmesModel {

    // devolve o ID gerado pelo banco para o filme
    public static int create(FilmesBean fb, Connection con) throws SQLException {
        PreparedStatement st;
        st = con.prepareStatement("INSERT INTO filmes (titulo, sinopse, idioma, classificacao_indicativa, duracao, data_lancamento) VALUES (?,?,?,?,?,?)", Statement.RETURN_GENERATED_KEYS);
        st.setString(1, fb.getTitulo());
        st.setString(2, fb.getSinopse());
        st.setString(3, fb.getIdioma());
        st.setString(4, fb.getClassificacao_indicativa());
        st.setInt(5, fb.getDuracao());
        st.setDate(6, fb.getData_lancamento());
        st.execute();
        ResultSet keys = st.getGeneratedKeys();
        keys.next();
        int id_filme = keys.getInt("id_filme");
        keys.close();
        st.close();
        return id_filme;
    }

    // liga um filme a um gênero 
    public static void addGenero(int id_filme, int id_genero, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement("INSERT INTO categorizacao (id_filme, id_genero) VALUES (?,?)");
        st.setInt(1, id_filme);
        st.setInt(2, id_genero);
        st.execute();
        st.close();
    }

    // nomes dos gêneros de um filme separados por vírgula
    public static String generosDoFilme(int id_filme, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement("SELECT g.nome FROM categorizacao c JOIN generos g ON g.id_genero = c.id_genero WHERE c.id_filme = ? ORDER BY g.nome");
        st.setInt(1, id_filme);
        ResultSet result = st.executeQuery();
        StringBuilder sb = new StringBuilder();
        while (result.next()) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(result.getString(1));
        }
        result.close();
        st.close();
        return sb.length() == 0 ? "(nenhum)" : sb.toString();
    }
    
    public static HashSet <FilmesBean> listAll(Connection con) throws SQLException {
        Statement st;
        HashSet <FilmesBean> list = new HashSet<>();
            st = con.createStatement();
            String sql = "SELECT id_filme, titulo, sinopse, idioma, classificacao_indicativa, duracao, data_lancamento FROM filmes";
            ResultSet result = st.executeQuery(sql);
            while (result.next()) {
                list.add(new FilmesBean(result.getInt(1), result.getString(2), result.getString(3), result.getString(4), result.getString(5), result.getInt(6), result.getDate(7)));
        }
        return list;
    }
    
    public static void delete(int id_filme, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement("DELETE FROM filmes WHERE id_filme = ?");
        st.setInt(1, id_filme);
        st.executeUpdate();
        st.close();
    }
    
    public static ArrayList<FilmesBean> listMaisLongosQueAMedia(Connection con) throws SQLException {
    ArrayList<FilmesBean> list = new ArrayList<>();
    Statement st = con.createStatement();
    String sql = "SELECT id_filme, titulo, sinopse, idioma, classificacao_indicativa, duracao, data_lancamento "
               + "FROM filmes " + "WHERE duracao > (SELECT AVG(duracao) FROM filmes) " + "ORDER BY duracao DESC";
    ResultSet result = st.executeQuery(sql);
    while (result.next()) {
        list.add(new FilmesBean(result.getInt(1), result.getString(2), result.getString(3),
                result.getString(4), result.getString(5), result.getInt(6), result.getDate(7)));
    }
    result.close();
    st.close();
    return list;
}
}