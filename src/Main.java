import java.util.Scanner;

public class Main {

          public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Digite seu nome, em seguida, o tipo de conta ");
              System.out.println("++++++++++++++++++++++++++++++++++++++++++++)");
              System.out.println("Para Conta Corrente, digite (corrente)");
              System.out.println("Para Conta Poupança, digite  (poupanca)");
              System.out.println("Para Investimentos, digite  (investimento)");
              System.out.println("++++++++++++++++++++++++++++++++++++++++++++");
            String input = scanner.nextLine();
            String[] partes = input.split(" ");

            String nome = partes[0];
            String tipoConta = partes[1];

                switch (tipoConta) {
                    case "corrente":
                    case "poupanca":
                    case "investimento":

                 System.out.println("Bem vindo(a), " + nome + "! Sua Conta: " + tipoConta + " Foi aberta com sucesso!");
                    break;
                default:
                    System.out.println("tipo de conta invalido");
                    break;
            }
            scanner.close();
        }
    }
