import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int opcaoContinuar = 0;
        double salarioHabitante = 0;
        double somaSalarios = 0;
        double maiorSalario = 0;

        int qtdAteUmMinimo = 0;
        int qtdFilhos = 0;
        int somaFilhos = 0;
        int totalHabitantes = 0;
        int numeroHabitante = 1;

        System.out.print("Digite o valor do salário mínimo: R$");
        double salarioMinimo = entrada.nextDouble();
        while (opcaoContinuar != 2) {
            System.out.println("Habitante " + numeroHabitante);
            System.out.print("Digite o seu salário: ");
            salarioHabitante = entrada.nextDouble();
            somaSalarios += salarioHabitante;
            if (salarioHabitante > maiorSalario) {
                maiorSalario = salarioHabitante;
            }
            if (salarioHabitante <= salarioMinimo) {
                qtdAteUmMinimo++;
            }
            System.out.print("Digite a sua quantidade de filhos: ");
            qtdFilhos = entrada.nextInt();
            somaFilhos += qtdFilhos;
            totalHabitantes++;
            numeroHabitante++;
            System.out.println("Continuar com a leitura de dados S/N?");
            System.out.println("1 (Sim)");
            System.out.println("2 (Não) - Finaliza");
            opcaoContinuar = entrada.nextInt();

            if (opcaoContinuar != 1 && opcaoContinuar != 2) {
                while (opcaoContinuar != 1 && opcaoContinuar != 2) {
                    System.out.println("Digite uma opção válida.");
                    System.out.println("Continuar com a leitura de dados S/N?");
                    System.out.println("1 (Sim)");
                    System.out.println("2 (Não) - Finaliza");
                    opcaoContinuar = entrada.nextInt();
                }
            }
        }
        double mediaSalarial = somaSalarios / totalHabitantes;
        System.out.println("População: " + totalHabitantes + " habitantes.");
        System.out.printf("Média do salário da população: R$%.2f\n", mediaSalarial);
        int mediaFilhos = somaFilhos / totalHabitantes;
        System.out.println("Média do número de filhos: " + mediaFilhos);
        System.out.println("Maior salário coletado: R$" + maiorSalario);
        double percentualAteUmMinimo = (double) qtdAteUmMinimo / totalHabitantes * 100;
        System.out.printf("Percentual de pessoas com salário de até 1 salário mínimo: %.2f " + "por cento", percentualAteUmMinimo);
    }
}