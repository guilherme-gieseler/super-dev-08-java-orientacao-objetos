package encapsulamento;

public class Produto {
    private int quantidade;
    private double preco;
    private String nome;

    public Produto(int quantidade, double preco, String nome){
     this.quantidade = quantidade;
     this.preco = preco;
     this.nome = nome;
    }

    public void setQuantidade(int quantidade){
        this.quantidade = quantidade;
    }

    public void setPreco(float preco){
        this.preco = preco;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public double getpreco(){
        return preco;
    }

    public float getQuantidade(){
        return quantidade;
    }

    public String getNome(){
        return nome;
    }
}
