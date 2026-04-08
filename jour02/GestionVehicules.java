package jour02;

public class GestionVehicules
{
    public static void main(String[] args)
    {
        Voiture renault = new Voiture("renault", 2000, 10000.0, 1500, 5, 80, 200000);
        renault.calculePrix(2026);
        renault.affiche();
    }
}

class Vehicule
{
    protected String    marque;
    protected int       date_achat;
    protected double    prix;
    protected double    prix_courant = -420.0;

    public Vehicule(String marque, int date_achat, double prix)
    {
        this.marque = marque;
        this.date_achat = date_achat;
        this.prix = prix;
    }

    public void affiche()
    {
        double e = 0;
    
        if (this.prix_courant != -420.0) e = this.prix_courant;

        System.out.printf("Marque: %s\nDate d'achat: %s\nPrix: %f\nPrix courant: %f", this.marque, this.date_achat, this.prix, e);
    }

    public void calculePrix(int anneeActuelle)
    {
        this.prix_courant = this.prix;
        int annee_i = this.date_achat;
    
        while (annee_i <= anneeActuelle)
        {
            this.prix_courant = this.prix_courant * 0.99;
            annee_i++;
        }
    }
}

class Voiture extends Vehicule
{
    protected int   cyl_cm3;
    protected int   portes;
    protected int   cv;
    protected long  km;

    public Voiture(String marque, int date_achat, double prix, int cyl, int portes, int cv, long km)
    {
        super(marque, date_achat, prix);
        this.cyl_cm3 = cyl;
        this.portes = portes;
        this.cv = cv;
        this.km = km;
    }

    @Override
    public void affiche()
    {
        super.affiche();
        System.out.printf("\nCylindrée: %d cm3\nPortes: %d\nPuissance: %d cv\nKilométrage: %d km", this.cyl_cm3, this.portes, this.cv, this.km);
    }

    @Override
    public void calculePrix(int anneeActuelle)
    {
        this.prix_courant = this.prix;
        int annee_i = this.date_achat;
        /* 2% pour chaque année depuis l'achat jusqu'à la date actuelle */
        while (annee_i <= anneeActuelle)
        {
            this.prix_courant = this.prix_courant * 0.98;
            annee_i++;
        }

        /* 5% pour chaque tranche de 10 000 km parcourus (on arrondit à la  tranche la plus proche) */
        long km_copy = this.km;
        while (km_copy > 0)
        {
            this.prix_courant = this.prix_courant * 0.95;
            km_copy = km_copy - 10000;
        }
        if (km_copy < -5000) this.prix_courant = this.prix_courant * 0.95;
    
        /* 10%  s'il  s'agit  d'un  véhicule  de  marque  "Renault"  ou  "Fiat"  (ou d'autres marques de votre choix) */
        if (this.marque.toLowerCase().equals(new String("renault")) || this.marque.toLowerCase().equals(new String("fiat"))) this.prix_courant = this.prix_courant * 0.90;

        /* et plus 20% s'il s'agit d'un véhicule de marque Ferrari ou Porsche. */
        if (this.marque.toLowerCase().equals(new String("ferrari")) || this.marque.toLowerCase().equals(new String("porsche"))) this.prix_courant = this.prix_courant * 1.20;
    
        if (this.prix_courant < 0) this.prix_courant = 0;
    }
}

class Avion extends Vehicule
{
    protected String    type_moteur;
    protected int       heures_vol;

    public Avion(String marque, int date_achat, double prix, String type_moteur, int heures)
    {
        super(marque, date_achat, prix);
        this.type_moteur = type_moteur;
        this.heures_vol = heures;
    }

    @Override
    public void affiche()
    {
        super.affiche();
        System.out.printf("\nType moteur: %s\nHeures de vol: %d", this.type_moteur, this.heures_vol);
    }

    @Override
    public void calculePrix(int anneeActuelle)
    {
        this.prix_courant = this.prix;
        /* 10% pour chaque tranche de 100 heures de vol s'il s'agit d'un avion à hélices. */
        int heures_copy = this.heures_vol;
        while (heures_copy >= 0 && this.type_moteur.toLowerCase().equals(new String("helices")))
        {
            heures_copy = heures_copy - 100;
            this.prix_courant = this.prix_courant * 0.90;
        }

        /* 10 % pour chaque tranche de 1000 heures de vol pour les autres types de moteurs. */
        while (heures_copy >= 0)
        {
            heures_copy = heures_copy - 100;
            this.prix_courant = this.prix_courant * 0.90;
        }

        if (this.prix_courant < 0) this.prix_courant = 0;
    }
}
