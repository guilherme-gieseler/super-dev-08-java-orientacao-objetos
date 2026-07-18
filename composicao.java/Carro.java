
public class Carro {
    private Motor motor;
    private String modelo;
    private String cor;
    private boolean escada;

    public Carro(Motor motor, String modelo, String cor, boolean escada){
        this.motor = motor;
        this.modelo = modelo;
        this.cor = cor;
        this.escada = escada;
    }

    public void setCor(String cor){
        this.cor = cor;
    }

     public void setmodelo(String modelo){
        this.modelo = modelo;
    }

     public void setmotor(Motor motor){
        this.motor = motor;
    }

     public void setEscada(boolean escada){
        this.escada = escada;
    }

    public Motor getMotor(){
        return motor;
    }

    public boolean isEscada(){
        return escada;
    }

    public String getcor(){
        return cor;
    }

    public String getmodelo(){
        return modelo;
    }


    @Override
    public String toString(){
        return String.format("""
        carro:
        Modelo: %s
        cor: %s
        tem escada: %s     
                """, modelo, cor, escada );
    }

}
