package jour03;

public class AbstractFinal
{
    public static void main(String[] arg)
    {
    A[] tab = new A[2];
    tab[0] = new B();
    tab[1] = new C();
    tab[0].b = 2;
    tab[1].c = 3;
    }
}


abstract class A
{
    int a;
}

class B extends A
{
    public int b;
}

class C extends A
{
    public double c = 1;
}

abstract class D extends A
{
    double d;
    int operation(int a)
    {
        return (a * 2);
    }
    abstract int calcul(int b);
}
