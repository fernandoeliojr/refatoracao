import java.time.LocalDate;

public class Emprestimo {
    private final Usuario usuario;
    private final Livro livro;
    private final LocalDate data;

    public Emprestimo(Usuario usuario, Livro livro, LocalDate data) {
        this.usuario = usuario;
        this.livro = livro;
        this.data = data;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Livro getLivro() {
        return livro;
    }

    public LocalDate getData() {
        return data;
    }
}
