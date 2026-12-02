/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author marce
 */

import java.sql.Date;

public class UsuariosBean {
    private int id_usuario;
    private String email;
    private String username;
    private String nome_exibicao;
    private String biografia;
    private Date data_cadastro;
    
    public UsuariosBean(int id_usuario, String email, String username, String nome_exibicao, String biografia, Date data_cadastro) {
    this.id_usuario = id_usuario;
    this.email = email;
    this.username = username;
    this.nome_exibicao = nome_exibicao;
    this.biografia = biografia;
    this.data_cadastro = data_cadastro;
    }

    /**
     * @return the id_usuario
     */
    public int getId_usuario() {
        return id_usuario;
    }

    /**
     * @param id_usuario the id_usuario to set
     */
    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    /**
     * @return the email
     */
    public String getEmail() {
        return email;
    }

    /**
     * @param email the email to set
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * @return the username
     */
    public String getUsername() {
        return username;
    }

    /**
     * @param username the username to set
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * @return the nome_exibicao
     */
    public String getNome_exibicao() {
        return nome_exibicao;
    }

    /**
     * @param nome_exibicao the nome_exibicao to set
     */
    public void setNome_exibicao(String nome_exibicao) {
        this.nome_exibicao = nome_exibicao;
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

    /**
     * @return the data_cadastro
     */
    public Date getData_cadastro() {
        return data_cadastro;
    }

    /**
     * @param data_cadastro the data_cadastro to set
     */
    public void setData_cadastro(Date data_cadastro) {
        this.data_cadastro = data_cadastro;
    }
    
    @Override
    public String toString() {
        return "ID: " + id_usuario + "\n" + "E-mail: " + email + "\n" + "Username: " + username + "\n" + "Nome: " + nome_exibicao + "\n" + "Biografia: " + biografia + "\n" + "Cadastro: " + data_cadastro + "\n";
    }
}
