import javax.sound.midi.Soundbank;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Biblioteca {

    private static List<Livro> livros = new ArrayList<>();

    public static void listarLivrosDisponiveis() {
        System.out.println("📚 Livros disponíveis:");
        boolean encontrou = false;
        for (Livro livro : livros) {
            if (livro.getStatus().equalsIgnoreCase("disponivel")) {
                System.out.println("- " + livro.getTitulo() + " - ID do livro: " + livro.getId());
                encontrou = true;
            }
        }
        if (!encontrou){
            System.out.println("Nenhum livro disponível");
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        Boolean Pergunta = true;
        Boolean LivroEncontrado = false;
        String Resposta;
        Integer RespostaID;
        String Nome;

        System.out.println("Informe seu nome: ");
        Nome = scanner.nextLine();

        System.out.println("Nome informado: " + Nome);


        livros.add(new Livro("Band of Brothers", "disponivel", 1));
        livros.add(new Livro("Harry Potter", "indisponivel", 2));
        livros.add(new Livro("O Hobbit", "disponivel", 3));

        while (Pergunta == true) {
            System.out.println("Você deseja ver os livros?");
            Resposta = scanner.nextLine();

            if (Resposta.equals("Nao")) {
                System.out.println("Saindo do loop");
                break;
            } else if (Resposta.equals("Sim")) {
                listarLivrosDisponiveis();
            }
            System.out.println("Escolha o livro digitando seu ID:");
            RespostaID = Integer.valueOf(scanner.nextLine());

            for (Livro livro : livros) {
                if (livro.getId() == RespostaID && livro.getStatus().equalsIgnoreCase("disponivel")) {
                    System.out.println("Livro escolhido: " + livro.getTitulo());
                    LivroEncontrado = true;
                    livro.setStatus("indisponivel");
                    break;
                } else if (LivroEncontrado == false) {
                    System.out.println("Livro não encontrado ou não disponível");
                    break;
                }
            }

            System.out.println("Continuar escolhendo livros?");
            Pergunta = Boolean.valueOf(scanner.nextLine());
        }
    }
}