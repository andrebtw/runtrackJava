package jour01;

import java.util.Scanner;

public class job08 {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);


        System.out.printf("Saisi un nombre: ");
        int nb = Integer.parseInt(scanner.nextLine());
        for (int i = 1; i <= nb; i++)
        {
            int cube = Math.powExact(i, 3);
            if (cube <= nb)
            {
                System.out.println(cube);
            }            
        }
        scanner.close();
    }
}
