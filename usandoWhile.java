public class usandoWhile {
    public static void main(String[] args) {
        double nota1, nota2;
        int contador = 1;
        
        java.util.Scanner 
        scanner = new java.util.Scanner(System.in);

        while (contador <=5){
            System.out.println("digite a nota 1: ");
            nota1 = scanner.nextDouble();

            System.out.println("digite a nota 2: ");
            nota2 = scanner.nextDouble();

            double media = (nota1 + nota2) / 2;

            System.out.printf("media das notas = %.1f\n\n", media);

            contador= contador + 1;
        }
    }
}