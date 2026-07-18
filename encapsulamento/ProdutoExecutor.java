package encapsulamento;
import javax.swing.JOptionPane;

public class ProdutoExecutor {
    public void executar(){
    Produto arroz = new Produto(7, 12.50, "arroz");

    Produto mouse = new Produto(5, 537, "ryzen570");

    JOptionPane.showMessageDialog(null, 
            "nome: "+ arroz.getNome() + "\n" + 
            "preço: "+ arroz.getpreco() + "\n" +
            "quantidade: "+ arroz.getQuantidade() + "\n");

    JOptionPane.showMessageDialog(null, 
            "nome: "+ mouse.getNome() + "\n" + 
            "preço: "+ mouse.getpreco() + "\n" +
            "quantidade: "+ mouse.getQuantidade() + "\n");
}
}