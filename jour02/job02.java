package jour02;


public class job02 {
    public static void main(String[] args) {
        E1 x = new E1();
        E2 y = new E2();
        E3 z = new E3();
        E4 v = new E4();
        E5 w = new E5();
        
        System.out.println(x.a);
        System.out.println(y.a);
        System.out.println(z.b);
        System.out.println(v.a);
        System.out.println(w.a);
    }
}

class E1
{
    int a = 1;
}

class E2 extends E1
{
    int b = 2;
}

class E3 extends E2 
{
    int c = 3;
}

class E4 extends E1 
{
    int d = 4;
}

class E5 extends E4
{
    int e = 5;
}

/*
 * job02.java:13: error: cannot find symbol
        System.out.println(y.c);
                            ^
  symbol:   variable c
  location: variable y of type E2
job02.java:15: error: cannot find symbol
        System.out.println(v.c);
                            ^
  symbol:   variable c
  location: variable v of type E4
2 errors


 */