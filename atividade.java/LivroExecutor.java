import javax.swing.JOptionPane;

public class LivroExecutor {
    public void executar(){
        executarLivro();}


    public void executarLivro(){
        Autor machado = new Autor("Machado de assis");
        Livro domCasmurro = new Livro(machado,"bom","Dom Casmurro");

        Autor Jane = new Autor("Jane Austen");
        Livro pridePrejudice = new Livro(Jane,"interessante","Pride and Prejudice");

        Autor vonGoethe = new Autor("von Goethe");
        Livro fausto = new Livro(vonGoethe,"legal","Fausto");

        JOptionPane.showMessageDialog(null,
            "Título: " + domCasmurro.getNome() +
            "\nAutor: " + domCasmurro.getautor().getNome() +
            "\nDescrição: " + domCasmurro.getDescricao());

        JOptionPane.showMessageDialog(null,
            "Título: " + pridePrejudice.getNome() +
            "\nAutor: " + pridePrejudice.getautor().getNome() +
            "\nDescrição: " + pridePrejudice.getDescricao());

        JOptionPane.showMessageDialog(null,
            "Título: " + fausto.getNome() +
            "\nAutor: " + fausto.getautor().getNome() +
            "\nDescrição: " + fausto.getDescricao());
    }
}

