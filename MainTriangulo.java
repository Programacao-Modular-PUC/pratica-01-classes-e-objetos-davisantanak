import java.util.Scanner;

public class MainTriangulo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor do cateto 1:");
        double c1 = sc.nextDouble();

        System.out.println("Digite o valor do cateto 2:");
        double c2 = sc.nextDouble();

        TrianguloRetangulo t = new TrianguloRetangulo(c1, c2);

        System.out.println("Hipotenusa: " + t.calculaHipotenusa());
        System.out.println("Área do triângulo: " + t.calculaArea());

        sc.close();
    }
}