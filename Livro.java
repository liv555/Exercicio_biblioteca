public class Livro {
    private String titulo;
    private String autor;
    private int ano;
    private double preco;
    private boolean emprestado;

    public Livro(String titulo, String autor, int ano, double preco) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.preco = preco;
        this.emprestado = false;
    }

    public void emprestar() {
        if (!emprestado) {
            emprestado = true;
            System.out.println(titulo + " foi emprestado.");
        } else {
            System.out.println(titulo + " já está emprestado.");
        }
    }

    public void devolver() {
        if (emprestado) {
            emprestado = false;
            System.out.println(titulo + " foi devolvido.");
        } else {
            System.out.println(titulo + " não estava emprestado.");
        }
    }

    public void aplicarDesconto(double percentual) {
        if (percentual > 0 && percentual <= 100) {
            preco -= preco * (percentual / 100);
            System.out.println("Novo preço de " + titulo + ": R$" + String.format("%.2f", preco));
        } else {
            System.out.println("Desconto inválido para " + titulo);
        }
    }

    // --- GETTERS que estavam faltando ---
    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAno() {
        return ano;
    }

    public double getPreco() {
        return preco;
    }

    public boolean isDisponivel() {
        return !emprestado;
    }
}