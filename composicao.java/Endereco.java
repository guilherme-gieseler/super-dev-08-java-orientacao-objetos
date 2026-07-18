public class Endereco {
    private String rua;
    private String cidade;
    private String numero;

    public Endereco(String rua,String numero,String cidade){
        this.rua=rua;
        this.numero=numero;
        this.cidade=cidade;
    }

    public void setRua(String rua){
        this.rua=rua;
    }

    public void setNumero(String numero){
        this.numero=numero;
    }

    public void setCidade(String cidade){
        this.cidade=cidade;
    }

    public String getrua(){
        return rua;
    }
    
    public String getcidade(){
        return cidade;
    }

     public String getnumero(){
        return numero;
    }

}
