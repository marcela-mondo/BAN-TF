/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author marce
 */
import java.sql.Date;

public class PessoasBean {
    private int id_pessoa;
    private String nome;
    private Date data_nascimento;
    private String biografia;
    
    public PessoasBean(int id_pessoa, String nome, Date data_nascimento, String biografia) {
    this.id_pessoa = id_pessoa;
    this.nome = nome;
    this.data_nascimento = data_nascimento;
    this.biografia = biografia;
    }
    
    
    /**
     * @return the id_pessoa
     */
    public int getId_pessoa() {
        return id_pessoa;
    }

    /**
     * @param id_pessoa the id_pessoa to set
     */
    public void setId_pessoa(int id_pessoa) {
        this.id_pessoa = id_pessoa;
    }

    /**
     * @return the nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * @param nome the nome to set
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * @return the data_nascimento
     */
    public Date getData_nascimento() {
        return data_nascimento;
    }

    /**
     * @param data_nascimento the data_nascimento to set
     */
    public void setData_nascimento(Date data_nascimento) {
        this.data_nascimento = data_nascimento;
    }

    /**
     * @return the biografia
     */
    public String getBiografia() {
        return biografia;
    }

    /**
     * @param biografia the biografia to set
     */
    public void setBiografia(String biografia) {
        this.biografia = biografia;
    }
    
    @Override
    public String toString() {
        return "ID: " + id_pessoa + "\n" + "Nome: " + nome + "\n" + "Nascimento: " + data_nascimento + "\n" + "Biografia: " + biografia + "\n";
    }
    
}

