package com.example.projetopdmii;

public class Slide {
    private String nome;
    private int imagem;
    private String texto;
    private int musica;

    public Slide(String nome, int imagem){
        this.nome = nome;
        this.imagem = imagem;
    }
    public Slide (String nome, int imagem, String texto){
        this.nome = nome;
        this.imagem = imagem;
        this.texto = texto;
    }

    public Slide(String nome, int imagem, String texto, int musica) {
        this.nome = nome;
        this.imagem = imagem;
        this.texto = texto;
        this.musica = musica;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getImagem() {
        return imagem;
    }

    public void setImagem(int imagem) {
        this.imagem = imagem;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public int getMusica() {
        return musica;
    }

    public void setMusica(int musica) {
        this.musica = musica;
    }
}
