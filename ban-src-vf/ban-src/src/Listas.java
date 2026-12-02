import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;

/** Listas curtas (ID - descrição) para o usuário escolher sem precisar decorar IDs. */
public class Listas {

    public static void usuarios(Connection con) throws SQLException {
        ArrayList<UsuariosBean> l = new ArrayList<>(UsuariosModel.listAll(con));
        l.sort(Comparator.comparingInt(UsuariosBean::getId_usuario));
        if (l.isEmpty()) System.out.println("  (nenhum usuário cadastrado)");
        for (UsuariosBean b : l) System.out.println("  " + b.getId_usuario() + " - " + b.getUsername());
    }

    public static void filmes(Connection con) throws SQLException {
        ArrayList<FilmesBean> l = new ArrayList<>(FilmesModel.listAll(con));
        l.sort(Comparator.comparingInt(FilmesBean::getId_filme));
        if (l.isEmpty()) System.out.println("  (nenhum filme cadastrado)");
        for (FilmesBean b : l) System.out.println("  " + b.getId_filme() + " - " + b.getTitulo());
    }

    public static void generos(Connection con) throws SQLException {
        ArrayList<GenerosBean> l = new ArrayList<>(GenerosModel.listAll(con));
        l.sort(Comparator.comparingInt(GenerosBean::getId_genero));
        if (l.isEmpty()) System.out.println("  (nenhum gênero cadastrado)");
        for (GenerosBean b : l) System.out.println("  " + b.getId_genero() + " - " + b.getNome());
    }

    public static void pessoas(Connection con) throws SQLException {
        ArrayList<PessoasBean> l = new ArrayList<>(PessoasModel.listAll(con));
        l.sort(Comparator.comparingInt(PessoasBean::getId_pessoa));
        if (l.isEmpty()) System.out.println("  (nenhuma pessoa cadastrada)");
        for (PessoasBean b : l) System.out.println("  " + b.getId_pessoa() + " - " + b.getNome());
    }

    public static void avaliacoes(Connection con) throws SQLException {
        ArrayList<String> l = AvaliacoesModel.listResumo(con);
        if (l.isEmpty()) System.out.println("  (nenhuma avaliação cadastrada)");
        for (String linha : l) System.out.println("  " + linha);
    }
 

    public static void comentarios(Connection con) throws SQLException {
        ArrayList<ComentariosBean> l = new ArrayList<>(ComentariosModel.listAll(con));
        l.sort(Comparator.comparingInt(ComentariosBean::getId_comentario));
        if (l.isEmpty()) System.out.println("  (nenhum comentário cadastrado)");
        for (ComentariosBean b : l) System.out.println("  " + b.getId_comentario() + " - " + b.getTexto());
    }
}
