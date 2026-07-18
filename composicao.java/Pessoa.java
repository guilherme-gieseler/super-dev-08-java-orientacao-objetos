public class Pessoa {
    private String nome;
    private String cpf;
    private int idade;
    private Endereco endereco;

    public Pessoa(String nome, String cpf, int idade, Endereco endereco){
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
        this.endereco = endereco;
    }

    public void setcpf(String cpf){
        this.cpf = cpf;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setidade(int idade){
        this.idade = idade;
    }

    public void setendereco(Endereco endereco){
        this.endereco = endereco;
    }

    public String getNome(){
        return nome;
    }

    public String getcpf(){
        return cpf;
    }

    public Endereco getendereco(){
        return endereco;
    }

    public int getidade(){
        return idade;
    }
}
