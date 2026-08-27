import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String name = scanner.nextLine();

        System.out.print("Digite sua idade: ");
        int age = scanner.nextInt();

        System.out.print("Digite sua altura (ex: 1,75 ou 1.75): ");
        String heightInput = scanner.next();
        double height = Double.parseDouble(heightInput.replace(",", "."));

        System.out.print("Digite seu peso (kg): ");
        double peso = scanner.nextDouble();

        System.out.println("\n--- Dados Cadastrados ---");
        System.out.println("Nome: " + name);
        System.out.println("Idade: " + age + " anos");
        System.out.println("Altura: " + height + "m");
        System.out.println("Peso: " + peso + "kg");

        if (age >= 18) {
            System.out.println("Status: Maior de idade");
        } else {
            System.out.println("Status: Menor de idade");
        }

        double imc = peso / Math.pow(height,2);

        if (imc < 18.5){
            System.out.println("Abaixo do peso");
        } else if (imc < 24.9){
            System.out.println("Peso normal");
        } else {
            System.out.println("Acima do peso");
        }

        System.out.println("IMC: " + imc);

        scanner.close();

    }
}
