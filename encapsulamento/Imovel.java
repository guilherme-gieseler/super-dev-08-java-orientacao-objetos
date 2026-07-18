package encapsulamento;

public class Imovel{

    private String endereco;
    private boolean possuiGaragem;
    private int quantidadeQuarto;
    private int quantidadeBanheiro;
    private int metragem;

    public void setQuantidadeQuarto(int quantidadeQuarto){
        this.quantidadeQuarto = quantidadeQuarto;
    }

    public void setQuantidadeBanheiro(int quantidadeBanheiro){
        this.quantidadeBanheiro = quantidadeBanheiro;
    }

    public void setMetragem(int metragem){
        this.metragem = metragem;
    }

    public void setPossuiGaragem(boolean possuiGaragem){
        this.possuiGaragem = possuiGaragem;
    }

    public void setEndereco(String endereco){
        this.endereco = endereco;
    }

    public int getQuantidadeQuarto(){
        return quantidadeQuarto;
    }

    public int getQuantidadeBanheiro(){
        return quantidadeBanheiro;
    }

    public int getmetragem(){
        return metragem;
    }

    public boolean getPossuiGaragem(){
        return possuiGaragem;
    }

    public String getEndereco(){
        return endereco;
    }

}