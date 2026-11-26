import java.util.Scanner;

public class ex2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double quantPessoas, consumo, media;
        int contador = 0, quantSetores;
        String nomeSetor;

        System.out.print("Informe o número de setores: ");
        quantSetores = entrada.nextInt();

        while (contador < quantSetores) {
            entrada.nextLine();

            System.out.print("Digite o nome do setor: ");
            nomeSetor = entrada.nextLine();

            System.out.print("Informe a quantidade de pessoas: ");
            quantPessoas = entrada.nextDouble();

            System.out.print("Informe o consumo de água em litros: ");
            consumo = entrada.nextDouble();

            media = consumo / quantPessoas;

            System.out.println("Nome do setor: " + nomeSetor);
            System.out.println("Quantidade de pessoas: " + quantPessoas);
            System.out.println("Consumo: " + consumo + " Litros");
            System.out.println("Consumo médio por pessoa: " + media + " Litros");

            if (media >= 50) {
                System.out.println("Consumo adequado");
            } else {
                System.out.println("Atenção: consumo elevado");
            }

            contador++;
        }

        entrada.close();
    }
}