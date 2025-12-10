public class usandoFor {
    public static void main(String[] args) {
        double n1, n2;
        java.util.Scanner
        scanner = new java.util.Scanner(System.in);

        for (int contador = 1; contador <= 5; contador++){
            System.out.println(" digite a nota 1: ");
            n1 = scanner.nextDouble();

            System.out.println("digite a nota 2: ");
            n2 = scanner.nextDouble();

            double media = (n1 + n2) / 2;
            System.out.printf("media das notas = %.2f\n\n", media);
        }
    }
}

