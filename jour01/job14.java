package jour01; 

import java.util.Scanner;

public class job14 {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Saisi un nombre: ");
        String nb = scanner.nextLine();

        char[] str = nb.toCharArray();
        char tmp;

        for (int i = 0; i < nb.length() / 2; i++)
        {
            tmp = str[nb.length() - i - 1];
            str[nb.length() - i - 1] = str[i];
            str[i] = tmp;
        }

        System.out.println(str);
        scanner.close();
    }
}
