import java.util.Scanner;

public class ex1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double nota1, nota2, nota3, nota4, media;
        int contador = 0, quantAlunos;
        String nomeAluno, disciplina;

        System.out.print("Informe a quantidade de alunos: ");
        quantAlunos = entrada.nextInt();

        while (contador < quantAlunos) {
            entrada.nextLine();

            System.out.print("Digite o nome do aluno: ");
            nomeAluno = entrada.nextLine();

            System.out.print("Informe uma disciplina: ");
            disciplina = entrada.nextLine();

            System.out.print("Digite as notas do aluno: ");
            nota1 = entrada.nextDouble();
            nota2 = entrada.nextDouble();
            nota3 = entrada.nextDouble();
            nota4 = entrada.nextDouble();

            media = (nota1 + nota2 + nota3 + nota4) / 4;

            System.out.println("Nome do aluno: " + nomeAluno);
            System.out.println("Disciplina: " + disciplina);
            System.out.println("Média: " + media);

            if (media >= 6) {
                System.out.println("Aluno aprovado");
            } else {
                System.out.println("Aluno reprovado");
            }

            contador++;
        }

        entrada.close();
    }
}