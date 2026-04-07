package jour02;

public class FiguresGeometriques
{
    public static void main(String[] args)
    {
        Rectangle r = new Rectangle(4, 10, 0, 10);
        Cercle c = new Cercle(10, 10, 5);
        RectangleColore rr = new RectangleColore(1, 1, 0, 10, 244);
        c.affiche();
        r.affiche();
        System.out.println(c.estInterieur(14, 14));
    }
}

class Cercle extends Figure
{
    protected double x;
    protected double y;
    protected double rayon;

    public Cercle(double x, double y, double rayon)
    {
        super(x, y);
        this.x = x;
        this.y = y;
        this.rayon = rayon;
    }

    public void affiche()
    {
        System.out.printf("x: %f; y: %f; rayon: %f\n", this.x, this.y, this.rayon);
    }

    public double getX()
    {
        return this.x;
    }

    public double getY()
    {
        return this.y;
    }

    public void setCentre(double x, double y)
    {
        this.x = x;
        this.y = y;
    }

    public double surface()
    {
        return (this.rayon * this.rayon) * Math.PI;
    }

    public boolean estInterieur(double x, double y)
    {
        /*the distance but i keep it non square to use less cpu power and compare it to the rayon ** 2 */
        if (((x - this.x) * (x - this.x)) + ((y - this.y) * (y - this.y)) <= this.rayon * this.rayon)
        {
            return true;
        }
        return false;
    }

    public double getRayon()
    {
        return this.rayon;
    }

    public void setRayon(double rayon)
    {
        this.rayon = rayon;
    }

}

class RectangleColore extends Rectangle
{
    protected int color;

    public RectangleColore(double largeur, double longueur, double x, double y, int color)
    {
        super(largeur, longueur, x, y);
        this.color = color;
    }
}

class Rectangle extends Figure
{
    protected double largeur;
    protected double longueur;

    public Rectangle(double largeur, double longueur, double x, double y)
    {
        super(x, y);
        this.largeur = largeur;
        this.longueur = longueur;
    }

    public double surface()
    {
        return this.largeur * this.longueur;
    }

    public double getLongeur()
    {
        return this.longueur;
    }

    public double getLargeur()
    {
        return this.longueur;
    }

    public void setLongeur(double longueur)
    {
        this.longueur = longueur;
    }

    public void setLargeur(double largeur)
    {
        this.largeur = largeur;
    }
}

class Figure
{
    protected double x;
    protected double y;

    public Figure(double x, double y)
    {
        this.x = x;
        this.y = y;
    }

    public void affiche()
    {
        System.out.printf("HERITAGE;;; x: %f; y: %f;", this.x, this.y);
    }

    public void setCentre(double x, double y)
    {
        this.x = x;
        this.y = y;
    }
}
