public class usandoDoWhile {
    public static void main(String[] args){
        double n1, n2;
        int count = 1;

        java.util.Scanner 
        scanner = new java.util.Scanner(System.in);

        do{
            System.out.println("digite a nota 1:");
            n1 = scanner.nextDouble();

            System.out.println("digite a nota 2:");
            n2 = scanner.nextDouble();

            double media = (n1 + n2) / 2;

            System.out.printf("media das notas = %.1f\n\n", media);
            count++;
        }while(count <= 5);
    }
}
