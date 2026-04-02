package jour01; 

public class job10 {
    public static void main(String[] args)
    {
        int nb = 1;

        for (int i = 8; i > 0; i--)
        {
            nb = nb * i;    
        }

        System.out.printf("Factorielle de 8: %d", nb);
    }
}
