package jour01;

import java.util.Scanner;

public class job05
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.printf("Saisi un nombre: ");
        int nb1 = Integer.parseInt(scanner.nextLine());
        System.out.printf("Saisi un nombre: ");
        int nb2 = Integer.parseInt(scanner.nextLine());
        
        int nb3 = Integer.parseInt(scanner.nextLine());

        System.out.println(Math.max(Math.max(nb1, nb2), nb3));
        scanner.close();
    }
}
