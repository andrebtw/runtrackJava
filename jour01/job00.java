package jour01;

public class job00
{
    public static void main(String[] args)
    {
        System.out.println("hi");
        char t = 't';
        String test = "test";
        int toto = 3;
        float s = 4.2f;
        boolean hey = false;

        System.out.println(t);
        System.out.println(test);
        System.out.println(toto);
        System.out.println(s);
        System.out.println(hey);

    }
}

/*
Exception in thread "main" java.lang.Error: Unresolved compilation problems: 
        Type mismatch: cannot convert from float to int
        bool cannot be resolved to a type

        at jour01.job0.main(job0.java:10)

On constate que on peu pas compiler si on assigne un nombre à virgule à un int
 */