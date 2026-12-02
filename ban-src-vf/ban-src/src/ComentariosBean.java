/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author marce
 */

import java.sql.Date;

public class ComentariosBean {
    private int id_comentario;
    private int id_avaliacao;
    private int id_usuario;
    private String texto;
    private Date data_criacao;
    
    public ComentariosBean(int id_comentario, int id_avaliacao, int id_usuario, String texto, Date data_criacao){
    this.id_comentario = id_comentario;
    this.id_avaliacao = id_avaliacao;
    this.id_usuario = id_usuario;
    this.texto = texto;
    this.data_criacao = data_criacao;
    }

    /**
     * @return the id_comentario
     */
    public int getId_comentario() {
        return id_comentario;
    }

    /**
     * @param id_comentario the id_comentario to set
     */
    public void setId_comentario(int id_comentario) {
        this.id_comentario = id_comentario;
    }

    /**
     * @return the id_avaliacao
     */
    public int getId_avaliacao() {
        return id_avaliacao;
    }

    /**
     * @param id_avaliacao the id_avaliacao to set
     */
    public void setId_avaliacao(int id_avaliacao) {
        this.id_avaliacao = id_avaliacao;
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
     * @return the texto
     */
    public String getTexto() {
        return texto;
    }

    /**
     * @param texto the texto to set
     */
    public void setTexto(String texto) {
        this.texto = texto;
    }

    /**
     * @return the data_criacao
     */
    public Date getData_criacao() {
        return data_criacao;
    }

    /**
     * @param data_criacao the data_criacao to set
     */
    public void setData_criacao(Date data_criacao) {
        this.data_criacao = data_criacao;
    }
    
    @Override
    public String toString() {
        return "ID: " + id_comentario + "\n" + "ID avaliação: " + id_avaliacao + "\n" + "ID usuário: " + id_usuario + "\n" + "Texto: " + texto + "\n" + "Criado em: " + data_criacao + "\n";
    }
}
