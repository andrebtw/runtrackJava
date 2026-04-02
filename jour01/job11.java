package jour01; 

import java.util.Scanner;

public class job11 {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Saisi un nombre: ");
        long input_nb = Integer.parseInt(scanner.nextLine());

        long nb = 1;

        for (long i = input_nb; i > 0; i--)
        {
            nb = nb * i;
        }

        System.out.printf("Factorielle de %d: %d", input_nb, nb);
        scanner.close();
    }
}
