import java.util.Scanner;
import conta.ContaBanco;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ContaBanco conta;

        System.out.println("Qual o número da sua conta ?");
        int numeroConta = sc.nextInt();
        sc.nextLine();

        System.out.println("Qual o seu nome ?");
        String nome = sc.nextLine();


        System.out.println("Você deseja realizar um deposito inicial (S/N)?");
        char response = sc.next().charAt(0);

        if(response == 'S'){
            System.out.println("Qual o valor do primeiro deposito?");
            double depositoInicial = sc.nextDouble();

            conta = new ContaBanco(numeroConta, nome, depositoInicial);
            System.out.println(conta);

            System.out.println("Coloque o valor que você deseja depositar ?");
            double valorDeposito = sc.nextDouble();
            conta.deposito(valorDeposito);

            System.out.println(conta);

            System.out.println("Qual valor você deseja sacar?");
            double valorSaque = sc.nextDouble();
            conta.saque(valorSaque);

            System.out.println(conta);
        } else {
            conta= new ContaBanco(numeroConta, nome);
            System.out.println(conta);
        }


        sc.close();




    }
}