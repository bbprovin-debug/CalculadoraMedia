package fag;
import java.util.Scanner;
public class Media {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        // Laço para 3 alunos
	        for (int i = 1; i <= 3; i++) {
	            System.out.print("\nDigite o nome do aluno " + i + ": ");
	            String nome = scanner.nextLine();

	            System.out.print("Digite a nota 1: ");
	            double n1 = scanner.nextDouble();

	            System.out.print("Digite a nota 2: ");
	            double n2 = scanner.nextDouble();

	            System.out.print("Digite a nota 3: ");
	            double n3 = scanner.nextDouble();
	            scanner.nextLine(); // consumir quebra de linha

	            // processamento
	            double media = calcularMedia(n1, n2, n3);
	            String status = verificarAprovacao(media);

	            // resultado
	            exibirResultado(nome, n1, n2, n3, media, status);
	        }

	        scanner.close();
	    }

	    // Método que calcula a média 
	    public static double calcularMedia(double n1, double n2, double n3) {
	        return (n1 + n2 + n3) / 3.0;
	    }

	    // método que verifica se o aluno foi aprovado ou reprovado
	    public static String verificarAprovacao(double media) {
	        if (media >= 7.0) {
	            return "Aprovado";
	        } else {
	            return "Reprovado";
	        }
	    }

	    // método que exibe o resultado
	    public static void exibirResultado(String nome, double n1, double n2, double n3, double media, String status) {
	        System.out.println("\nAluno: " + nome);
	        System.out.println("Nota 1: " + n1);
	        System.out.println("Nota 2: " + n2);
	        System.out.println("Nota 3: " + n3);
	        System.out.printf("Média: %.2f\n", media);
	        System.out.println("Status: " + status);
	    }
	    
	}
