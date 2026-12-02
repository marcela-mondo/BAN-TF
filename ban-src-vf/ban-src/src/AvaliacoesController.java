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

public class AvaliacoesController {

    public void createAvaliacao(Connection con) throws SQLException {
        { Scanner input = Principal.IN;
			System.out.println("Insira os seguintes dados para fazer uma nova avaliação: ");
			System.out.println("Usuários cadastrados:");
			Listas.usuarios(con);
			System.out.print("ID do usuário: ");
			int id_usuario = input.nextInt();
			System.out.println("Filmes cadastrados:");
			Listas.filmes(con);
			System.out.print("ID do filme: ");
			int id_filme = input.nextInt();
			System.out.print("Nota (1 a 5): ");
			int nota = input.nextInt();
			input.nextLine();
			System.out.print("Texto da avaliação: ");
			String texto_avaliacao = input.nextLine();
			System.out.print("Data em que assistiu (dd/mm/aaaa): ");
			String texto = input.nextLine();
			Date data_assistido = Date.valueOf(LocalDate.parse(texto, DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT)));

			AvaliacoesBean ab = new AvaliacoesBean(0, id_usuario, id_filme, nota, texto_avaliacao, data_assistido);
			AvaliacoesModel.create(ab, con);
		}
        
        System.out.println("Avaliação criada com sucesso!!");
    }
    
    public void listarAvaliacoes(Connection con) throws SQLException {
        HashSet<AvaliacoesBean> all = AvaliacoesModel.listAll(con);
        Iterator<AvaliacoesBean> it = all.iterator();
        while (it.hasNext()) {
            System.out.println(it.next().toString());
        }
    }   
    
    public void removerAvaliacoes(Connection con) throws SQLException {
        Scanner input = Principal.IN;
        Listas.avaliacoes(con);
        System.out.print("Informe o ID da avaliação a ser excluída: ");
        int id_avaliacao  = input.nextInt();
        AvaliacoesModel.delete(id_avaliacao, con);
        System.out.println("Avaliação excluída com sucesso!!");
    }

    // consulta com JOIN entre avaliacoes, usuarios e filmes
    public void listarAvaliacoesFilmeUsuario(Connection con) throws SQLException{
        java.util.ArrayList<String> all = AvaliacoesModel.listComFilmeEUsuario(con);
        if (all.isEmpty()) {
            System.out.println("Nenhuma avaliação encontrada.");
        }
        for (String linha : all) {
            System.out.println(linha);
        }
    }
}
