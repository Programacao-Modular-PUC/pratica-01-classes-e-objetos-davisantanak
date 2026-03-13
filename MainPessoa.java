import java.util.Scanner;

public class MainPessoa {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Nome:");
        String nome = sc.nextLine();

        System.out.println("Sobrenome:");
        String sobrenome = sc.nextLine();

        System.out.println("Idade:");
        int idade = sc.nextInt();

        System.out.println("Altura:");
        double altura = sc.nextDouble();

        System.out.println("Peso:");
        double peso = sc.nextDouble();

        Pessoa p = new Pessoa(nome, sobrenome, idade, altura, peso);

        double imc = p.calculaIMC();

        System.out.println("IMC: " + imc);
        System.out.println("Classificação: " + p.informaObesidade());

        sc.close();
    }
}