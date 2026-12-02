/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author marce
 */
import java.sql.Date;

public class FilmesBean {
    private int id_filme;
    private String titulo;
    private String sinopse;
    private String idioma;
    private String classificacao_indicativa;
    private int duracao;
    private Date data_lancamento;

    
    public FilmesBean(int id_filme, String titulo, String sinopse, String idioma, String classificacao_indicativa, int duracao, Date data_lancamento){
    this.id_filme = id_filme;
    this.titulo = titulo;
    this.sinopse = sinopse;
    this.idioma = idioma;
    this.classificacao_indicativa = classificacao_indicativa;
    this.duracao = duracao;
    this.data_lancamento = data_lancamento;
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
     * @return the titulo
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * @param titulo the titulo to set
     */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /**
     * @return the sinopse
     */
    public String getSinopse() {
        return sinopse;
    }

    /**
     * @param sinopse the sinopse to set
     */
    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    /**
     * @return the idioma
     */
    public String getIdioma() {
        return idioma;
    }

    /**
     * @param idioma the idioma to set
     */
    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    /**
     * @return the classificacao_indicativa
     */
    public String getClassificacao_indicativa() {
        return classificacao_indicativa;
    }

    /**
     * @param classificacao_indicativa the classificacao_indicativa to set
     */
    public void setClassificacao_indicativa(String classificacao_indicativa) {
        this.classificacao_indicativa = classificacao_indicativa;
    }

    /**
     * @return the duracao
     */
    public int getDuracao() {
        return duracao;
    }

    /**
     * @param duracao the duracao to set
     */
    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    /**
     * @return the data_lancamento
     */
    public Date getData_lancamento() {
        return data_lancamento;
    }

    /**
     * @param data_lancamento the data_lancamento to set
     */
    public void setData_lancamento(Date data_lancamento) {
        this.data_lancamento = data_lancamento;
    }
    
    
    @Override
    public String toString() {
        return "ID: " + id_filme + "\n" + "Título: " + titulo + "\n" + "Sinopse: " + sinopse + "\n" + "Idioma: " + idioma + "\n" + "Classificação: " + classificacao_indicativa + "\n" + "Duração (min): " + duracao + "\n" + "Lançamento: " + data_lancamento + "\n";
    }
    
    
}
