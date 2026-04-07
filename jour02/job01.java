package jour02;

class Toto 
{
    int toto = 0;
    public Toto()
    {
        toto = toto + 1;
    }
}
public class job01 
{
    public static void main(String[] tutu)
    {
        Toto t1 = new Toto();
        Toto t2 = new Toto();
        // System.out.println("Toto : " + toto);
    }
}

/*
 * job01.java:17: error: cannot find symbol
        System.out.println("Toto : " + toto);
                                       ^
  symbol:   variable toto
  location: class job01
1 error
 */
