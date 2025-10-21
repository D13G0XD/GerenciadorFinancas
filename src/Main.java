import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Transacao> transacoes = new ArrayList<>();
        int option;

        do {
            System.out.println("--- Bem vindo ao gerenciando de finanças ----\n");
            System.out.println("1 - Adicionar uma nova transação");
            System.out.println("2 - Listar transações");
            System.out.println("3 - Ver balanço");
            System.out.println("4 - Salvar extrato");
            System.out.println("5 - Sair\n");
            System.out.print("Digite a opção que você deseja realizar: ");
            option = input.nextInt();

        } while (option != 0);



    }
}