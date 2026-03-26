public class Ksiazka {
    private String tytul;
    private String autor;
    private int liczbaStron;
    private boolean dostepna;

    public Ksiazka(String tytul, String autor, int liczbaStron, boolean dostepna){
    this.tytul = tytul;
    this.autor = autor;
    this.liczbaStron = liczbaStron;
    this.dostepna = dostepna;

    }
}

public class Czytelnik{
    private String imie;
    private String nazwisko;
    private int numerKarty;
    private int liczbaWypozyczen;
    public Czytelnik( String imie, String nazwisko,int numerKarty){
this.imie = imie;
this.nazwisko = nazwisko;
this.numerKarty = numerKarty;
this.liczbaWypozyczen = 0;
    }
    public void wypiszDane(){
        System.out.println(imie+""+nazwisko+"Karta:"+numerKarty+"Wypozyczone"+liczbaWypozyczen);
    }
    public void zwiekszLiczbeWypozyczen(){
liczbaWypozyczen++
    }
    public void zmniejszLiczbeWypozyczen(){
if (liczbaWypozyczen <0)
liczbaWypozyczen--
    }
}
public class Biblioteka{
    private Ksiazka[] ksiazki;
    private int liczbaKsiazek;

    public Biblioteka(int pojemnosc){
        this.ksiazki=new Ksiazka[pojemnosc];
        this liczbaKsiazek=0;
    }
    public void dodajKsiazke(Ksiazka ksiazka){
if(liczbaKsiazek<ksiazki.leght){
    ksiazki[liczbaKsiazek++]=ksiazka;
}
else{
System.out.println("Nie ma miejsca")

    }
    }
    public void wypiszDostepneKsiazki(){
        for(int i=0; i<liczbaKsiazek; i++){
if(ksiazki[i].isDostepna());
ksiazki[i].wypiszinfo();
        }
    }   
public void znajdzKsiazkePoTytule(){
    for(int i=0; i<liczbaKsiazek; i++){
if(ksiazki[i].getTytul());
ksiazki[i].equals(tytul);
    }
}
    public void policzDostepneKsiazki(){
        for(int i=0; i<liczbaKsiazek; i++);
        if(ksiazki[i].quantityDostepnych());
      ksiazki[i].wypiszDostepneKsiazki();
    }
    public void wypozyczKsiazke(String tytul, Czytelnik czytelnik){
        for(int i=0; i<liczbaKsiazek; i++);{
        if(ksiazki[i].getTytul().equals.(tytul)&& ksiazka[i].isDostepna());{
            ksiazka[i].wypozycz();
            czytelnik.zwiekszLiczbeWypozyczen();
            System.out.println("Wypozyczono:"+tytul);
            return:
        }
    }
    System.out.println("Nie znaleziono")
    }
public void zwrocKsiazke(String tytul, Czytelnik czytelnik){
    for(int i=0; i<liczbaKsiazek; i++);{
if(ksiazki[i].getTytul().equals.(tytul)&& ! ksiazka[i].isDostepna());{
    ksiazki[i].zwroc();
    czytelnik.zmniejszLiczbeWypozyczen();
    System.out.println("Zwrocono"+tytul);
}
    }
    return;
}
public void main{
    public static void main (String[] agrs){
        Biblioteka biblio = new Biblioteka(5);
        biblio.dodajKsiazke(new Ksiazka("Add","Sofia Sokurenko","100",true));
        biblio.dodajKsiazke(new Ksiazka("Plus","Viktoria Nesterenko","50",true));

    }
    czytelnik Igor = new czytelnik("Igor","Burlaew","488");
    System.out.println("---Stan poczatkowy---");
    biblio.wypiszDostepneKsiazki();
    System.out.println("---Akcja:Wypozyczenie---");
    biblio.wypozyczKsiazke("Add","Igor");
    igor wypiszDane();
    czytelnik Katia = new czytelnik("Katia","Trochumenko","576");
    System.out.println("---Stan poczatkowy---");
    biblio.znajdzKsiazkePoTytule();
    System.out.println("---Znalezono---");
    biblio.wypozyczKsiazke("Plus","Katia");
    katia wypiszDane();
    }
}
