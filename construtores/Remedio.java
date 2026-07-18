package construtores;
import java.time.LocalDate;

public class Remedio {
    private String nome;
    private int miligramagem;
    private boolean generico;
    private LocalDate dataVencimento;
    private String fabricante;
   
   public Remedio(String nome,int miligramagem,boolean generico,LocalDate dataVencimento){
    setNome(nome);
    setMiligramagem(miligramagem);
    setGenerico(generico);
    setDataVencimento(null);

   }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getMiligramagem() {
        return miligramagem;
    }
    public void setMiligramagem(int miligramagem) {
        this.miligramagem = miligramagem;
    }
    public boolean isGenerico() {
        return generico;
    }
    public void setGenerico(boolean generico) {
        this.generico = generico;
    }
    public LocalDate getDataVencimento() {
        return dataVencimento;
    }
    public void setDataVencimento(LocalDate dataVencimento) {
        this.dataVencimento = dataVencimento;
    }
    public String getFabricante() {
        return fabricante;
    }
    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    
}
