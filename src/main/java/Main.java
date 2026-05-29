import java.util.Scanner;

import static api.Requests.requestApiGrifinoria;
import static api.Requests.requestApiSonserina;

public class Main {

    public static void main(String[] args) {
        int escolha;
        Scanner sc = new Scanner(System.in);

        do {
            escolha = -1;
            System.out.println("Digite o nome do bruxo: (ou sair para sair da aplicação)");
            String bruxoNome = sc.nextLine();


            while (escolha != 0 && escolha != 1 && escolha != 2) {
                System.out.println("""
                                   Escolha uma casa +
                                    1 - Grifinoria +
                                    2 - Sonserina +
                                    0 - Sair""");
                if (sc.hasNextInt()) {
                    escolha = sc.nextInt();
                }
                else {
                    System.out.println("Erro: Digite um número!");
                }
                sc.nextLine();
            }

            switch (escolha) {
                case 1:
                    requestApiGrifinoria(bruxoNome);
                    break;
                case 2:
                    requestApiSonserina(bruxoNome);
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
            }
        } while (escolha != 0);
    }
}
