import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String name = scanner.nextLine();

        System.out.print("Digite sua idade: ");
        int age = scanner.nextInt();

        System.out.print("Digite sua altura (ex: 1,75 ou 1.75): ");
        double height = scanner.nextDouble();

        System.out.println("\n--- Dados Cadastrados ---");
        System.out.println("Nome: " + name);
        System.out.println("Idade: " + age + " anos");
        System.out.println("Altura: " + height + "m");

        if (age >= 18) {
            System.out.println("Status: Maior de idade");
        } else {
            System.out.println("Status: Menor de idade");
        }

        scanner.close();

    }
}
