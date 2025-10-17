import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Entrez le premier nombre : ");
        double num1 = input.nextDouble();

        System.out.print("Entrez le deuxième nombre : ");
        double num2 = input.nextDouble();

        System.out.print("Entrez l'opérateur (+, -, *, /) : ");
        char operator = input.next().charAt(0);

        double result;

        switch (operator) {
            case '+':
                result = num1 + num2;
                System.out.println("Résultat : " + result);
                break;

            case '-':
                result = num1 - num2;
                System.out.println("Résultat : " + result);
                break;

            case '*':
                result = num1 * num2;
                System.out.println("Résultat : " + result);
                break;

            case '/':
                if (num2 == 0) {
                    System.out.println("Erreur : Division par zéro !");
                } else {
                    result = num1 / num2;
                    System.out.println("Résultat : " + result);
                }
                break;

            default:
                System.out.println("Opérateur invalide !");
        }

        input.close();
    }
}