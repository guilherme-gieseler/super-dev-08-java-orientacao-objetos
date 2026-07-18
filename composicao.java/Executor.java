
public class Executor {
    public void executar(){
        executarCarro();}

    public void executarCarro(){
        Motor motorPalio = new Motor(150,"flex");

        Carro palio = new Carro(motorPalio, "palio com escada", "vermelho", true);

        System.out.println(palio.toString());
        System.out.println(motorPalio.toString());
    }    
}

