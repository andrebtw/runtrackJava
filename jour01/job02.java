package jour01;

import java.util.Scanner;

public class job02
{
    public static void main(String[] args)
    {
        System.out.printf("Prénom: ");
        Scanner scanner = new Scanner(System.in);

        String prenom = scanner.nextLine();
        System.out.printf("Bonjour %s ", prenom);
        scanner.close();
    }
}
