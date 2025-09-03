import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Lista lista = new Lista();

        for (int i = 0; i < 3; i++) {
            System.out.print("Digite um número qualquer: ");
            int numero = input.nextInt();
            lista.adicionarNoFinal(numero);
        }
        
        System.out.println();
        System.out.println("Lista atual:");
        lista.listar();
        
        System.out.println();
        System.out.println("Adicionando no final: 50");
        lista.adicionarNoFinal(50);
        lista.listar();
        
        System.out.println();
        System.out.println("Adicionando na posição 2: 13");
        lista.adicionarPorPosicao(1, 13);
        lista.listar();
    }
}

