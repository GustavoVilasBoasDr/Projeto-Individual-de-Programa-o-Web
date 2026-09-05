package com.projeto.individual;

public class Livro {
    private Integer id_livro;
    private String titulo;
    private String autor;
    private Double nota;
    private Integer fk_genero;
    private String dataLeitura;
    private String formato;
    private Boolean reler;
    private String nomeGenero;

    public Livro() {
    }

    public Livro(Integer id_livro, String titulo, String autor, Double nota, Integer fk_genero,
                 String dataLeitura, String formato, Boolean reler, String nomeGenero) {
        this.id_livro = id_livro;
        this.titulo = titulo;
        this.autor = autor;
        this.nota = nota;
        this.fk_genero = fk_genero;
        this.dataLeitura = dataLeitura;
        this.formato = formato;
        this.reler = reler;
        this.nomeGenero = nomeGenero;
    }

    public Integer getId_livro() {
        return id_livro;
    }

    public void setId_livro(Integer id_livro) {
        this.id_livro = id_livro;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Double getNota() {
        return nota;
    }

    public void setNota(Double nota) {
        this.nota = nota;
    }

    public Integer getFk_genero() {
        return fk_genero;
    }

    public void setFk_genero(Integer fk_genero) {
        this.fk_genero = fk_genero;
    }

    public String getDataLeitura() {
        return dataLeitura;
    }

    public void setDataLeitura(String dataLeitura) {
        this.dataLeitura = dataLeitura;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    public Boolean getReler() {
        return reler;
    }

    public void setReler(Boolean reler) {
        this.reler = reler;
    }

    public String getNomeGenero() {
        return nomeGenero;
    }

    public void setNomeGenero(String nomeGenero) {
        this.nomeGenero = nomeGenero;
    }
}
