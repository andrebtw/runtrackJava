package jour02;

class Personne
{
    public String name;
    public String prenom;

    protected String birth_date;
    protected String birth_place;

    private String address;
    private String phone;

    public Personne(String name, String prenom, String birth_date, String birth_place, String address, String phone)
    {
        this.name = name;
        this.prenom = prenom;
        this.birth_date = birth_date;
        this.birth_place = birth_place;
        this.address = address;
        this.phone = phone;
    }
}

public class job00 {
    public static void main(String[] args)
    {
        Personne p = new Personne("name", "pre", "birth", "place", "fesf", "87238");
        System.out.println(p.prenom);
    }
}
