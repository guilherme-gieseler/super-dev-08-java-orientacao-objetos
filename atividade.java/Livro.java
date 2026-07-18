
public class Livro {
    private Autor autor;
    private String descricao;
    private String nome;

    public Livro(Autor autor, String descricao, String nome){
        this.autor = autor;
        this.descricao = descricao;
        this.nome = nome;
    }

    public void setNome(String nome){
        this.nome=nome;
    }

    public String getNome(){
        return nome;
    }

    public void setDescricao(String descricao){
        this.descricao=descricao;
    }

    public String getDescricao(){
        return descricao;
    }

    public void setAutor(Autor autor){
        this.autor=autor;
    }

    public Autor getautor(){
        return autor;
    }
    
}
