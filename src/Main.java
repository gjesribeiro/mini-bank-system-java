import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Saldo atual: ");
        double saldo_atual = sc.nextDouble();

        while (saldo_atual < 0) {
            System.out.println("Valor inválido, digite novamente: ");
            saldo_atual = sc.nextDouble();
        }

        System.out.println("-------------------------");
        System.out.println("--------- CAIXA ---------");
        System.out.println("-------------------------");
        System.out.println("(1) - Depositar");
        System.out.println("(2) - Sacar");
        System.out.println("(3) - Saldo");
        System.out.println("(4) - Sair");
        System.out.printf("Saldo Atual: %.2f%n", saldo_atual);
        System.out.print("Digite: ");
        int option = sc.nextInt();

        while (option != 4) {
            if (option > 4 || option <= 0) {
                System.out.println("Esta opção não existe, digite novamente.");

                //depósito
            } else if (option == 1) {
                System.out.println("Digite o valor: ");
                double deposit = sc.nextDouble();
                while (deposit <= 0) {
                    System.out.println("Valor inválido para depósito.");
                    System.out.print("Digite novamente: ");
                    deposit = sc.nextDouble();
                } saldo_atual += deposit;

                //saque
            } else if (option == 2) {
                System.out.println("Digite o valor: ");
                double sacar = sc.nextDouble();
                while (sacar <= 0) {
                    System.out.println("Valor inválido para saque.");
                    System.out.print("Digite novamente: ");
                    sacar = sc.nextDouble();
                }
                while (sacar > saldo_atual) {
                    System.out.println("Saldo Insuficiente");
                    System.out.printf("Saldo Atual: %.2f%n", saldo_atual);
                    System.out.print("Digite outro valor para saque: ");
                    sacar = sc.nextDouble();
                    if (sacar <= 0) {
                        System.out.println("Valor inválido para saque.");
                        System.out.print("Digite novamente: ");
                        sacar = sc.nextDouble();
                    }
                } saldo_atual -= sacar;

                // ver saldo
            } else  if (option == 3) {
                System.out.printf("Saldo Atual: %.2f%n", saldo_atual);
            }
            System.out.println("(1) - Depositar");
            System.out.println("(2) - Sacar");
            System.out.println("(3) - Saldo");
            System.out.println("(4) - Sair");
            System.out.printf("Saldo Atual: %.2f%n", saldo_atual);
            System.out.print("Digite: ");
            option = sc.nextInt();
        }
        if (option == 4) {
            System.out.println("Até mais");
        }
        sc.close();
    }
}