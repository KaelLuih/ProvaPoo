package TratamentoDeErros;

import java.util.Scanner;

public class ErroMenuPrincipal {

    public static int ErroMenu() {
        Scanner input = new Scanner(System.in);
        int menuCorreto;

        while (true) {
            System.out.println("Digite a opção:");
            String opcao = input.nextLine();
  
            try {
                menuCorreto = Integer.parseInt(opcao);
                return menuCorreto; 
            } catch (NumberFormatException erro) {
                System.out.println("Erro: número de formato inválido. Tente novamente.");
            }
        }
    

    }
}