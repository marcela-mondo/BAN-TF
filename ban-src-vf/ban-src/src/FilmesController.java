/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author marce
 */
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;
import java.util.ArrayList;

public class FilmesController {

    public void createFilme(Connection con) throws SQLException {
        Scanner input = Principal.IN;

        if (GenerosModel.listAll(con).isEmpty()) {
            System.out.println("Cadastre um gênero!");
            return;
        }

        System.out.println("Insira os seguintes dados para cadastrar um novo filme: ");
        System.out.print("Título: ");
        String titulo = input.nextLine();
        System.out.print("Sinopse: ");
        String sinopse = input.nextLine();
        System.out.print("Idioma original: ");
        String idioma = input.nextLine();
        System.out.print("Classificação indicativa (L, 10, 12, 14, 16, 18): ");
        String classificacao_indicativa = input.nextLine();
        System.out.print("Duração (minutos): ");
        int duracao = input.nextInt();
        input.nextLine();
        System.out.print("Data de lançamento (dd/mm/aaaa): ");
        String texto = input.nextLine();
        Date data_lancamento = Date.valueOf(LocalDate.parse(texto, DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT)));

        // pede os gêneros até ter pelo menos um válido
        HashSet<Integer> existentes = new HashSet<>();
        for (GenerosBean g : GenerosModel.listAll(con)) {
            existentes.add(g.getId_genero());
        }
        java.util.LinkedHashSet<Integer> escolhidos = new java.util.LinkedHashSet<>();
        while (escolhidos.isEmpty()) {
            System.out.println("Gêneros cadastrados:");
            Listas.generos(con);
            System.out.print("IDs dos gêneros do filme, separados por vírgula (mínimo 1): ");
            for (String parte : input.nextLine().split(",")) {
                try {
                    int id = Integer.parseInt(parte.trim());
                    if (existentes.contains(id)) {
                        escolhidos.add(id);
                    } else {
                        System.out.println("Gênero " + id + " não existe.");
                    }
                } catch (NumberFormatException e) {
                    if (!parte.trim().isEmpty()) {
                        System.out.println("Ignorado (não é um número): " + parte.trim());
                    }
                }
            }
            if (escolhidos.isEmpty()) {
                System.out.println("Informe pelo menos um gênero válido.");
            }
        }

        // filme e gêneros são gravados juntos: ou entra tudo, ou nada
        con.setAutoCommit(false);
        try {
            FilmesBean fb = new FilmesBean(0, titulo, sinopse, idioma, classificacao_indicativa, duracao, data_lancamento);
            int id_filme = FilmesModel.create(fb, con);
            for (int id_genero : escolhidos) {
                FilmesModel.addGenero(id_filme, id_genero, con);
            }
            con.commit();
        } catch (SQLException e) {
            con.rollback();
            throw e;
        } finally {
            con.setAutoCommit(true);
        }
        System.out.println("Filme cadastrado com sucesso!!");
    }
    
    public void listarFilmes(Connection con) throws SQLException {
        HashSet<FilmesBean> all = FilmesModel.listAll(con);
        Iterator<FilmesBean> it = all.iterator();
        while(it.hasNext()) {
            FilmesBean fb = it.next();
            System.out.println(fb.toString().trim());
            System.out.println("Gêneros: " + FilmesModel.generosDoFilme(fb.getId_filme(), con) + "\n");
        }
    }

    public void removerFilmes(Connection con) throws SQLException {
        Scanner input = Principal.IN;
        Listas.filmes(con);
        System.out.print("Informe o ID do filme a ser excluído: ");
        int id_filme  = input.nextInt();
        FilmesModel.delete(id_filme, con);
        System.out.println("Filme excluído com sucesso!!");
    }
    
    public void listarFilmesMaisLongos(Connection con) throws SQLException {
        ArrayList<FilmesBean> lista = FilmesModel.listMaisLongosQueAMedia(con);
        System.out.println("Filmes com duração acima da média");
        if (lista.isEmpty()) {
            System.out.println("Nenhum filme encontrado.");
        }
        for (FilmesBean fb : lista) {
            System.out.println(fb.toString());
        }
    }
}