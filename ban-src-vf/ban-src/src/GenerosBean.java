/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author marce
 */

public class GenerosBean {
    private int id_genero;
    private String nome;  
    
    public GenerosBean (int id_genero, String nome) {
    	this.id_genero = id_genero;
    	this.nome = nome;
    	
    }

    /**
     * @return the id_genero
     */
    public int getId_genero() {
        return id_genero;
    }

    /**
     * @param id_genero the id_genero to set
     */
    public void setId_genero(int id_genero) {
        this.id_genero = id_genero;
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
    
    @Override
    public String toString() {
        return "ID: " + id_genero + "\n" + "Nome: " + nome + "\n";
    }
    
}
