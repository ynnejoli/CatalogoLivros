package model;
public class Livro {
    private int id;
    private String titulo;
    private String autor;
    private int ano;
    private String genero;
    private String sinopse;
    private String imagem;
    public Livro() {}
    public Livro(int id, String titulo, String autor, int ano, String genero, String sinopse, String imagem) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.genero = genero;
        this.sinopse = sinopse;
        this.imagem = imagem;
    }
    public int getId(){ return id; }
    public void setId(int id){ this.id = id; }
    public String getTitulo(){ return titulo; }
    public void setTitulo(String titulo){ this.titulo = titulo; }
    public String getAutor(){ return autor; }
    public void setAutor(String autor){ this.autor = autor; }
    public int getAno(){ return ano; }
    public void setAno(int ano){ this.ano = ano; }
    public String getGenero(){ return genero; }
    public void setGenero(String genero){ this.genero = genero; }
    public String getSinopse(){ return sinopse; }
    public void setSinopse(String sinopse){ this.sinopse = sinopse; }
    public String getImagem(){ return imagem; }
    public void setImagem(String imagem){ this.imagem = imagem; }
}
