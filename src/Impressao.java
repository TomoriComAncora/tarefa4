import java.util.Scanner;

public class Impressao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String nome = scanner.nextLine();

        repeticaoNome(nome);

        contagemCrescDescre();


    }

    public static void contagemCrescDescre() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um número inteiro: ");
        if (scanner.hasNext()) {
            int numero = scanner.nextInt();
            System.out.println("Crescente");
            for (int i = 0; i < numero; i++) {
                System.out.println(i + " ");
            }

            System.out.println("Descrescente");
            for (int i = numero; i >= 0; i--){
                System.out.println(i + " ");
            }
        }
    }

    public static void repeticaoNome(String nome){
        if(nome.length() > 6){
            int i = nome.length();
            while (i > 0){
                System.out.println(nome);
                i--;
            }
        }else {
            System.out.println(nome);
        }
    }
}
