import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

public class Biblioteca {
    private static final Logger LOGGER = Logger.getLogger(Biblioteca.class.getName());
    private final List<Livro> livros = new ArrayList<>();
    private final List<Emprestimo> emprestimos = new ArrayList<>();

    public void adicionarLivro(String titulo, String autor, int ano) {
        Livro l = new Livro(titulo, autor, ano);
        l.setDisponivel(true);
        livros.add(l);
        LOGGER.info(() -> "Livro adicionado: " + titulo);
    }

    public boolean realizarEmprestimo(Usuario usuario, String tituloLivro) {
        Optional<Livro> livroOpt = encontrarLivroDisponivel(tituloLivro);
        if (livroOpt.isPresent()) {
            Livro l = livroOpt.get();
            Emprestimo e = new Emprestimo(usuario, l, LocalDate.now());
            emprestimos.add(e);
            l.setDisponivel(false);
            LOGGER.info(() -> "Empréstimo realizado: " + usuario.getNome() + " pegou " + l.getTitulo());
            usuario.notificar("Empréstimo realizado: " + l.getTitulo() + " em " + e.getData());
            return true;
        }
        LOGGER.info(() -> "Livro não disponível: " + tituloLivro);
        return false;
    }

    private Optional<Livro> encontrarLivroDisponivel(String titulo) {
        return livros.stream()
                .filter(l -> l.getTitulo().equalsIgnoreCase(titulo) && l.isDisponivel())
                .findFirst();
    }

    public List<Emprestimo> listarEmprestimos() {
        // devolve uma cópia para preservar encapsulamento
        return new ArrayList<>(emprestimos);
    }

    public List<Livro> listarCatalogo() {
        return new ArrayList<>(livros);
    }

    // demonstração simples de relatório para console
    public void relatorioLivros() {
        livros.forEach(l -> System.out.println(l.getTitulo() + " - " + l.getAutor() + " (" + l.getAno() + ")"));
    }
}
