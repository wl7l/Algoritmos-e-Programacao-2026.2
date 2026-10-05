import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int dia = 1;
        double[] vendasDia = new double[5];
        double vendastotal = 0;
        double vendasmedia = 0;

        for (int i = 0; i <= 4; i++) {
            System.out.print("Total de vendas do dia " + dia + ": R$");
            vendasDia[i] = input.nextDouble();
            vendastotal += vendasDia[i];
            dia++;

        }
        System.out.printf("Faturamento total acumulado: R$%.2f\n",vendastotal);
        vendasmedia = vendastotal / 5;
        System.out.printf("Média diária de vendas da semana: R$%.2f\n",vendasmedia);

        if (vendasDia[0] < vendasmedia) {
            System.out.println("Segunda-feira ficou abaixo da média com R$" + vendasDia[0]);}
        if (vendasDia[1] < vendasmedia) {
            System.out.println("Terça-feira ficou abaixo da média com R$" + vendasDia[1]);}
        if (vendasDia[2] < vendasmedia) {
            System.out.println("Quarta-feira ficou abaixo da média com R$" + vendasDia[2]);}
        if (vendasDia[3] < vendasmedia) {
            System.out.println("Quinta-feira ficou abaixo da média com R$" + vendasDia[3]);}
        if (vendasDia[4] < vendasmedia) {
            System.out.println("Sexta-feira ficou abaixo da média com R$" + vendasDia[4]);}
    }
}