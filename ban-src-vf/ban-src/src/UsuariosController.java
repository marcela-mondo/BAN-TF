import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;

public class UsuariosController {

    public void createUsuario(Connection con) throws SQLException {
        { Scanner input = Principal.IN;
			System.out.println("Insira os seguintes dados para criar um novo usuário: ");
			System.out.print("E-mail: ");
			String email = input.nextLine();
			System.out.print("Nome de usuário: ");
			String username = input.nextLine();
			System.out.print("Nome: ");
			String nome_exibicao = input.nextLine();
			System.out.print("Biografia: ");
			String biografia = input.nextLine();
			Date data_cadastro = Date.valueOf(LocalDate.now());

			UsuariosBean ub = new UsuariosBean(0, email, username, nome_exibicao, biografia, data_cadastro);
			UsuariosModel.create(ub, con);
		}
        System.out.println("Usuário criado com sucesso!!");
    }
    
    public void listarUsuarios(Connection con) throws SQLException {
        HashSet<UsuariosBean> all = UsuariosModel.listAll(con);
        Iterator<UsuariosBean> it = all.iterator();
        while (it.hasNext()) {
            System.out.println(it.next().toString());
        }
    }
    
public void removerUsuario(Connection con) throws SQLException {
    Scanner input = Principal.IN;
    Listas.usuarios(con);
        System.out.print("Informe o ID do usuário a ser excluído: ");
    int id_usuario = input.nextInt();
    UsuariosModel.delete(id_usuario, con);
    System.out.println("Usuário excluído com sucesso!!");
    }
}
