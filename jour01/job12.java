package jour01; 

import java.util.Scanner;

public class job12 {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Saisi un nombre: ");
        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i <= n; i++)
        {
            if (i % 2 == 0)
            {
                System.out.printf("%d;", i);
            }
        }
        scanner.close();
    }
}
