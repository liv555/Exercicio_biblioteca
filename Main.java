codigo main:
public class Main {
    public static void main(String[] args) {
        Livro[] livros = new Livro[10];

        livros[0] = new Livro("Dom Casmurro", "Machado de Assis", 1899, 39.90);
        livros[1] = new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 1943, 29.90);
        livros[2] = new Livro("1984", "George Orwell", 1949, 45.00);
        livros[3] = new Livro("A Revolução dos Bichos", "George Orwell", 1945, 34.50);
        livros[4] = new Livro("Orgulho e Preconceito", "Jane Austen", 1813, 42.00);
        livros[5] = new Livro("Capitães da Areia", "Jorge Amado", 1937, 38.90);
        livros[6] = new Livro("Grande Sertão: Veredas", "João Guimarães Rosa", 1956, 55.00);
        livros[7] = new Livro("O Alquimista", "Paulo Coelho", 1988, 32.00);
        livros[8] = new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 1881, 40.00);
        livros[9] = new Livro("A Hora da Estrela", "Clarice Lispector", 1977, 36.00);

        for (Livro livro : livros) {
            livro.emprestar();
            livro.devolver();
            livro.aplicarDesconto(10);
            System.out.println();
        }
    }
}