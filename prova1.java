import java.util.Scanner;

public class prova1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("nota 1: ");
        double n1 = scanner.nextDouble();

        System.out.println("nota 2: ");
        double n2 = scanner.nextDouble();

        double b1 = (n1 + n2) / 2;

        System.out.println("nota 3: ");
        double n3 = scanner.nextDouble();

        System.out.println("nota 4: ");
        double n4 = scanner.nextDouble();

        double b2 = (n3 + n4) / 2;
        double s1 = (b1 + b2) / 2;

        System.out.println("nota 5: ");
        double n5 = scanner.nextDouble();

        System.out.println("nota 6: ");
        double n6 = scanner.nextDouble();

        double b3 = (n5 + n6) / 2;

        System.out.println("nota 7: ");
        double n7 = scanner.nextDouble();

        System.out.println("nota 8: ");
        double n8 = scanner.nextDouble();

        double b4 = (n7 + n8) / 2;
        double s2 = (b3 + b4) / 2;

        double mFinal = (s1 + s2) /2;


        System.out.println("1º Bimestre: " + b1);
        System.out.println("2º Bimestre: " + b2);
        System.out.println("1º Semestre: " + s1);
        System.out.println("----------------------");
        System.out.println("3º Bimestre: " + b3);
        System.out.println("4º Bimestre: " + b4);
        System.out.println("2º Semestre: " + s2);
        System.out.println("----------------------");
        System.out.println("Média Final: " + mFinal);


        scanner.close();
    }
}
