import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Bem-vindo! Por favor, informe os dois números que deseja comparar: ");

        int num1 = input.nextInt();
        int num2 = input.nextInt();


        if (num1 > num2) {
            System.out.println("O maior número é: " + num1);

        } else if ( num1 < num2){
            System.out.println("O maior número é: " + num2);

        } else {
            System.out.println("Os números são iguais!");
        }


        input.close();
    }
}