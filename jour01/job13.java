package jour01; 

import java.util.Scanner;

public class job13 {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Saisi un nombre entre 0 et 9: ");
        int n = Integer.parseInt(scanner.nextLine());
        if (n > 9 && n < 1)
        {
            System.exit(1);
        }
        for (int i = 1; i <= n; i++)
        {
            System.out.printf("Table de %d: ", i);
            for (int j = 0; j <= 10; j++)
            {
                System.out.printf("%d;", i * j);
            }
            System.out.println();
        }
        scanner.close();
    }
}
