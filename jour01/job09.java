package jour01;

import java.util.Scanner;

public class job09 {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.printf("Saisi ton age: ");
        int age = Integer.parseInt(scanner.nextLine());
        if (age < 18)
        {
            System.out.println("Tu es mineur.e");
        }
        else
        {
            System.out.println("Tu es majeur.e");
        }
        scanner.close();
    }
}
