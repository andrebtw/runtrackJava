package jour01;

import java.util.Scanner;

public class job04
{
    public static void main(String[] args)
    {
        System.out.printf("Saisi un nombre: ");
        Scanner scanner = new Scanner(System.in);

        String nb_str = scanner.nextLine();
        int nb = Integer.parseInt(nb_str);
        System.out.printf("Bonjour %d ", nb * nb);
        scanner.close();
    }
}
