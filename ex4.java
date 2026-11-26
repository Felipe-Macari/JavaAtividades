import java.util.Scanner;

public class ex4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String nomeAluno, respostaUsuario, disciplina;
        double nota1, nota2, nota3, nota4, media;

        do {
            System.out.print("Informe o nome do aluno: ");
            nomeAluno = entrada.nextLine();

            System.out.print("Informe a disciplina: ");
            disciplina = entrada.nextLine();

            System.out.print("Informe as 4 notas do aluno: ");
            nota1 = entrada.nextDouble();
            nota2 = entrada.nextDouble();
            nota3 = entrada.nextDouble();
            nota4 = entrada.nextDouble();

            media = (nota1 + nota2 + nota3 + nota4) / 4;

            System.out.println("\n=========== RESUMO DAS OPERAÇÕES ============");
            System.out.println("Aluno: " + nomeAluno);
            System.out.println("Disciplina: " + disciplina);
            System.out.println("Media: " + media);

            if (media > 6) {
                System.out.println("Aluno aprovado");
            } else {
                System.out.println("Aluno reprovado!");
            }

            entrada.nextLine();

            System.out.print("Deseja cadastrar outro aluno? (S/N): ");
            respostaUsuario = entrada.nextLine();

        } while (!respostaUsuario.equalsIgnoreCase("N"));

        System.out.println("Programa encerrado com sucesso!");

        entrada.close();
    }
}