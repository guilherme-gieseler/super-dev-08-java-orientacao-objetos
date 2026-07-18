package construtores;

import java.time.LocalDate;
import java.util.zip.DataFormatException;

public class Executor {
    public void executar(){
        executarRemedio();
    }



    private void executarRemedio(){
        Remedio paracetamol = new Remedio("paracetamol", 500, false, LocalDate.of(2026,7,12) );
    
        String remedioGenerico=paracetamol.isGenerico() == true ? "sim" : "nao";

        String nomeFabricante = paracetamol.getFabricante() != null ? paracetamol.getFabricante(): "sem fabricante";

        DateFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String dataFormatada = formatador.format(paracetamol.getDataVencimento());


    
    }
}
