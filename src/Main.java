import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;


        while (continuar) {

            System.out.print("Digite seu nome: ");
            String name = scanner.nextLine();

            System.out.print("Digite sua idade: ");
            int age = scanner.nextInt();

            System.out.print("Digite sua altura (ex: 1,75 ou 1.75): ");
            String heightInput = scanner.next();
            double height = Double.parseDouble(heightInput.replace(",", "."));

            System.out.print("Digite seu peso (kg): ");
            String pesoInput = scanner.next();
            double peso = Double.parseDouble(pesoInput.replace(",", "."));

            scanner.nextLine(); // toda vez q salva algo na memoria tem um \n no final e ele ficou ali no peso pq o .next() guarda tudo

            System.out.println("\n--- Dados Cadastrados ---");
            System.out.println("Nome: " + name);
            System.out.println("Idade: " + age);
            System.out.println("Altura: " + height + "m");
            System.out.println("Peso: " + peso + "kg");


            double imc = calcularIMC(peso, height);
            String classificao = classificarIMC(imc);

            System.out.printf("IMC: %.2f\n", imc);
            System.out.println("Resultado: " + classificao);

            boolean isMaior = verificarMaioridade(age);

            System.out.println("Maior de idade: " + isMaior);

            System.out.print("Deseja calcular outro IMC? (s/n): ");
            String ans = scanner.nextLine();

            if (ans.equalsIgnoreCase("n")) {
                continuar = false;
                System.out.println("--- Programa Finalizado ---");
            }
        }

        scanner.close();

    }

    // Criacao de Metodos novos, lembrar de passar os argumentos

    public static double calcularIMC(double peso, double height){
        return peso / Math.pow(height, 2);
    }

    public static String classificarIMC(double imc){
        if (imc < 18.5){
            return "Abaixo do peso";
        } else if (imc <= 24.9){
            return "Peso normal";
        } else {
            return "Acima do peso";
        }
    }

    public static boolean verificarMaioridade(int age){

        return age >= 18;

        /*
        if(age >= 18){
            return true;
        } else {
            return false;
        }
        */
    }

}
