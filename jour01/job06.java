package jour01;

import java.util.Scanner;

public class job06
{
    public static void main(String[] args)
    {
        double avg = 0.0;
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < 5; i++)
        {
            System.out.printf("Saisi un nombre: ");
            avg = avg + Integer.parseInt(scanner.nextLine());
        }
        System.out.println(avg / 5);
        scanner.close();
    }
}
