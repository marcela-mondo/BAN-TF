/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author marce
 */
import java.sql.Date;

public class AvaliacoesBean {
    private int id_avaliacao;
    private int id_usuario;
    private int id_filme;
    private int nota;
    private String texto_avaliacao;
    private Date data_assistido;
    
    public AvaliacoesBean(int id_avaliacao, int id_usuario, int id_filme, int nota, String texto_avaliacao, Date data_assistido){
    this.id_avaliacao = id_avaliacao;
    this.id_usuario = id_usuario;
    this.id_filme = id_filme;
    this.nota = nota;
    this.texto_avaliacao = texto_avaliacao;
    this.data_assistido = data_assistido;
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
     * @return the id_filme
     */
    public int getId_filme() {
        return id_filme;
    }

    /**
     * @param id_filme the id_filme to set
     */
    public void setId_filme(int id_filme) {
        this.id_filme = id_filme;
    }

    /**
     * @return the nota
     */
    public int getNota() {
        return nota;
    }

    /**
     * @param nota the nota to set
     */
    public void setNota(int nota) {
        this.nota = nota;
    }

    /**
     * @return the texto_avaliacao
     */
    public String getTexto_avaliacao() {
        return texto_avaliacao;
    }

    /**
     * @param texto_avaliacao the texto_avaliacao to set
     */
    public void setTexto_avaliacao(String texto_avaliacao) {
        this.texto_avaliacao = texto_avaliacao;
    }

    /**
     * @return the data_assistido
     */
    public Date getData_assistido() {
        return data_assistido;
    }

    /**
     * @param data_assistido the data_assistido to set
     */
    public void setData_assistido(Date data_assistido) {
        this.data_assistido = data_assistido;
    }
    
    @Override
    public String toString() {
        return "ID: " + id_avaliacao + "\n" + "ID usuário: " + id_usuario + "\n" + "ID filme: " + id_filme + "\n" + "Nota: " + nota + "\n" + "Texto: " + texto_avaliacao + "\n" + "Assistido em: " + data_assistido + "\n";
    }    
}
