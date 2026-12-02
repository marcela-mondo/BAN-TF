import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

/**
 *
 * @author marcela e gabriela
 */
public class Principal {
    static final Scanner IN = new Scanner(System.in);

    public static void main(String[] args) throws SQLException {
        Conexao c = new Conexao();
        Connection con = c.getConnection();
        int op = 0;
            do {
                op = menu();
                try {
                    switch (op) {
                        case 1: new UsuariosController().createUsuario(con);
                                 break;
                        case 2: new FilmesController().createFilme(con);
                                 break;
                        case 3: new GenerosController().createGenero(con);
                                 break;
                        case 4: new PessoasController().createPessoa(con);
                                 break;
                        case 5: new AvaliacoesController().createAvaliacao(con);
                                 break;
                        case 6: new ComentariosController().createComentario(con);
                                 break;
                        case 7: new UsuariosController().removerUsuario(con);
                                 break;
                        case 8: new FilmesController().removerFilmes(con);
                                 break;
                        case 9: new GenerosController().removerGeneros(con);
                                 break;
                        case 10: new PessoasController().removerPessoas(con);
                                 break;
                        case 11: new AvaliacoesController().removerAvaliacoes(con);
                                 break;
                        case 12: new ComentariosController().removerComentarios(con);
                                 break;
                        case 13: new UsuariosController().listarUsuarios(con);
                                 break;
                        case 14: new FilmesController().listarFilmes(con);
                                 break;
                        case 15: new GenerosController().listarGeneros(con);
                                 break;
                        case 16: new PessoasController().listarPessoas(con);
                                 break;
                        case 17: new AvaliacoesController().listarAvaliacoes(con);
                                 break;
                        case 18: new ComentariosController().listarComentarios(con);
                                 break;
                        case 19: new AvaliacoesController().listarAvaliacoesFilmeUsuario(con);
                                 break;
                        case 20: new FilmesController().listarFilmesMaisLongos(con);
                                 break;
                    }
                } catch (SQLException ex) {
                    System.out.println(ex.getMessage());
                    continue;
                }
            } while (op > 0 && op < 21);

        con.close();
    }

    
    private static int menu() {
        System.out.println("");
        System.out.println("Informe o número da opção que desejas executar: ");

        System.out.println("--- Cadastrar ---");
        System.out.println(" 1 - Usuário");
        System.out.println(" 2 - Filme");
        System.out.println(" 3 - Gênero");
        System.out.println(" 4 - Pessoa");
        System.out.println(" 5 - Avaliação");
        System.out.println(" 6 - Comentário");

        System.out.println("--- Remover ---");
        System.out.println(" 7 - Usuário");
        System.out.println(" 8 - Filme");
        System.out.println(" 9 - Gênero");
        System.out.println("10 - Pessoa");
        System.out.println("11 - Avaliação");
        System.out.println("12 - Comentário");

        System.out.println("--- Listar todos ---");
        System.out.println("13 - Usuários");
        System.out.println("14 - Filmes");
        System.out.println("15 - Gêneros");
        System.out.println("16 - Pessoas");
        System.out.println("17 - Avaliações");
        System.out.println("18 - Comentários");

        System.out.println("--- Consultas ---");
        System.out.println("19 - Avaliações com filme e usuário");
        System.out.println("20 - Filmes mais longos que a média");

        System.out.println("Digite qualquer outro valor para sair");
        System.out.print("Sua opção: ");
        Scanner input = Principal.IN;
        int op = input.nextInt();
        input.nextLine();
        return op;
    }
}
