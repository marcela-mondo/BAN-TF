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
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;

public class ComentariosController {

    public void createComentario(Connection con) throws SQLException {
        { Scanner input = Principal.IN;
			System.out.println("Insira os seguintes dados para comentar uma avaliação: ");
			System.out.println("Avaliações cadastradas:");
			Listas.avaliacoes(con);
			System.out.print("ID da avaliação: ");
			int id_avaliacao = input.nextInt();
			System.out.println("Usuários cadastrados:");
			Listas.usuarios(con);
			System.out.print("ID do usuário: ");
			int id_usuario = input.nextInt();
			input.nextLine();
			System.out.print("Comentário: ");
			String comentario = input.nextLine();
			Date data_criacao = Date.valueOf(LocalDate.now());

			ComentariosBean cb = new ComentariosBean(0, id_avaliacao, id_usuario, comentario, data_criacao);
			ComentariosModel.create(cb, con);
		}
        System.out.println("Comentário criado com sucesso!!");
    }
 //arrumar isso 
    public void listarComentarios (Connection con) throws SQLException {
        HashSet<ComentariosBean> all = ComentariosModel.listAll(con);
        Iterator<ComentariosBean> it = all.iterator();
        while(it.hasNext()) {
            System.out.println(it.next().toString());
        }
    }
    
    public void removerComentarios(Connection con) throws SQLException {
        Scanner input = Principal.IN;
        Listas.comentarios(con);
        System.out.print("Informe o ID do comentário a ser excluído: ");
        int id_comentario  = input.nextInt();
        AvaliacoesModel.delete(id_comentario, con);
        System.out.println("Comentário excluído com sucesso!!");
    } 
}