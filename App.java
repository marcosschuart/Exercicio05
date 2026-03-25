//Nome: Marcos Schuart Nobre de Lima Palhares
//Matrícula: 1261931350

import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leia = new Scanner(System.in);
        int num; int somaTotal = 0;

        System.out.println("Digite um número(0 para encerrar):");
        num = leia.nextInt();

        while (num != 0) {
             somaTotal += num;
            System.out.println("Digite um número(0 para encerrar):");
            num = leia.nextInt();
        }
       

        System.out.printf("A soma total dos números digitados é: %d",somaTotal);

    }
}
