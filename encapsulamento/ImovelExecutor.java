package encapsulamento;

import javax.swing.JOptionPane;

public class ImovelExecutor{
    public void executar(){
        Imovel imovelLoriLori = new Imovel();

        imovelLoriLori.setQuantidadeQuarto(5);
        imovelLoriLori.setQuantidadeBanheiro(3);
        imovelLoriLori.setMetragem(150);
        imovelLoriLori.setPossuiGaragem(true);
        imovelLoriLori.setEndereco("Rua das Maçãs");

        JOptionPane.showMessageDialog(null, 
            "ENDEREÇO: "+ imovelLoriLori.getEndereco() + "\n" + 
            "METRAGEM: "+ imovelLoriLori.getmetragem() + "\n" +
            "qnt QUARTOS: "+ imovelLoriLori.getQuantidadeQuarto() + "\n" +
            "qnt BANHEIROS: "+ imovelLoriLori.getQuantidadeBanheiro() + "\n" +
            "há GARAGEM? "+ imovelLoriLori.getPossuiGaragem() + "\n"
        );
    }
}