public class App {
    
    //public static void main(String[] args) throws Exception {
    //  System.out.println("Hello, World!");
    //}

    public static void main(String[] args){
        Biblioteca b = new Biblioteca();
        b.adicionarLivro("O Senhor dos Anéis", "J.R.R. Tolkien", 1954);
        b.adicionarLivro("Refatoração", "Martin Fowler", 2020);

        Usuario u = new Usuario("Maria", 28, "maria@gmail.com");

        b.realizarEmprestimo(u, "O Senhor dos Anéis");
        b.realizarEmprestimo(u, "Refatoração");

        b.listarEmprestimos().forEach(e -> System.out.println("Usuário: " + e.getUsuario().getNome() + ", Livro: " + e.getLivro().getTitulo() + ", Data: " + e.getData()));
    }
}
