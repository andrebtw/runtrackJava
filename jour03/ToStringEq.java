package jour03;

class ToStringEq
{
    public static void main(String[] args)
    {
        System.out.println("Test 1 :");
        Rectangle rect = new Rectangle(12.5, 4.0);
        System.out.println(rect);
        System.out.println();

        System.out.println("Test 2: ");
        // le type de rect1 est RectangleColore
        // l'objet contenu dans rect1 est de type RectangleColore
        RectangleColore rect1 = new RectangleColore(12.5, 4.0, "rouge");
        System.out.println(rect1);
        System.out.println();


        System.out.println("Test 3 :");


        // le type de rect2 est Rectangle
        // l'objet contenu dans rect2 est de type RectangleColore
        Rectangle  rect2 = new RectangleColore(25.0/2, 8.0/2, new String("rouge"));
        System.out.println(rect2);

        System.out.println (rect1.equals(rect2)); // 1.
        System.out.println (rect2.equals(rect1)); // 2.
        System.out.println(rect1.equals(null));   // 3.
        System.out.println (rect.equals(rect1));  // 4.
        System.out.println (rect1.equals(rect));  // 5.
    }
}

class Rectangle
{
    public double largeur;
    public double longueur;

    public Rectangle(double largeur, double longueur)
    {
        this.largeur = largeur;
        this.longueur = longueur;
    }

    @Override
    public String toString()
    {
        return "largeur" + this.largeur + "\nlongueur:" + this.longueur;
    }

    public boolean equals(Rectangle r)
    {
        if (r == null || getClass() != r.getClass()) return false;
        if (r.largeur == this.largeur && r.longueur == this.longueur) return true;
        return false;
    }
}

class RectangleColore extends Rectangle
{
    public String color;

    public RectangleColore(double largeur, double longueur, String color)
    {
        super(largeur, longueur);
        this.color = color;
    }

    @Override
    public String toString()
    {
        return super.toString() + "\ncouleur:" + this.color;
    }

    public boolean equals(RectangleColore r)
    {
        if (r == null || getClass() != r.getClass()) return false;
        if (super.equals(r) && this.color.equals(r.color)) return true;
        return false;
    }
}
