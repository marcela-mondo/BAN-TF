/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author marce
 */
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;

public class GenerosController {

    public void createGenero(Connection con) throws SQLException {
        { Scanner input = Principal.IN;
			System.out.println("Insira os seguintes dados para criar um novo gênero: ");
			System.out.print("Nome: ");
			String nome = input.nextLine();

			GenerosBean gb = new GenerosBean(0, nome);
			GenerosModel.create(gb, con);
		}
        System.out.println("Gênero criado com sucesso!!");
    }
    
 public void listarGeneros(Connection con) throws SQLException {
        HashSet<GenerosBean> all = GenerosModel.listAll(con);
        Iterator<GenerosBean> it = all.iterator();
        while (it.hasNext()) {
            System.out.println(it.next().toString());
        }
    }
 
    public void removerGeneros(Connection con) throws SQLException {
        Scanner input = Principal.IN;
        Listas.generos(con);
        System.out.print("Informe o ID do gênero a ser excluído: ");
        int id_genero  = input.nextInt();
        GenerosModel.delete(id_genero, con);
        System.out.println("Gênero excluído com sucesso!!");
    } 
}

