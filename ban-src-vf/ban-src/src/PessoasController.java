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
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;
import java.sql.Date;


public class PessoasController {

    public void createPessoa(Connection con) throws SQLException {
    { Scanner input = Principal.IN;
		System.out.println("Insira os seguintes dados para cadastrar uma nova pessoa: ");
		System.out.print("Nome: ");
		String nome = input.nextLine();
		System.out.print("Data de nascimento (dd/mm/aaaa): ");
		String texto = input.nextLine();
		Date data_nascimento = Date.valueOf(LocalDate.parse(texto, DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT)));
		System.out.print("Biografia: ");
		String biografia = input.nextLine();

		PessoasBean pb = new PessoasBean(0, nome, data_nascimento, biografia);
		PessoasModel.create(pb, con);
	}
    System.out.println("Pessoa cadastrada com sucesso!!");
}

   public void listarPessoas(Connection con) throws SQLException {
        HashSet<PessoasBean> all = PessoasModel.listAll(con);
        Iterator<PessoasBean> it = all.iterator();
        while(it.hasNext()) {
            System.out.println(it.next().toString());
        }
    }
   
    public void removerPessoas(Connection con) throws SQLException {
        Scanner input = Principal.IN;
        Listas.pessoas(con);
        System.out.print("Informe o ID da pessoa a ser excluída: ");
        int id_pessoa  = input.nextInt();
        PessoasModel.delete(id_pessoa, con);
        System.out.println("Pessoa excluída com sucesso!!");
    }
}

