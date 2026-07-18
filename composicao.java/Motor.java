
public class Motor {
    private double cilindradas;
    private String combustivel;

    public Motor(double cilindradas, String combustivel){
        this.cilindradas = cilindradas;
        this.combustivel = combustivel;
    }

    public void setCilindradas(double cilindradas){
        this.cilindradas = cilindradas;
    }

    public void setCombustivel(String combustivel){
        this.combustivel = combustivel;
    }

    public double getCilindradas(){
        return cilindradas;
    }

    public String getcombustivel(){
        return combustivel;
    }

    @Override
    public String toString(){
        return "motor:/nCilindradas: "+cilindradas + "\nCombustivel: " + combustivel;
    }

}
