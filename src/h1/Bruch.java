package h1;

public class Bruch {
    public int zaehler;
    public int nenner;

    //Konstruktor:

    public Bruch(int zaehler, int nenner){
        this.zaehler = zaehler;
        this.nenner = nenner;
    }

    private int ggT(int x, int y){
        if (x == 0){
            return y;
        }
        if (y == 0){
            return x;
        }
        x = Math.abs(x); //mache Zahlen positiv
        y = Math.abs(y);

            while (y!=0){
                int rest = x % y;
                x = y;
                y = rest;   //funktioniert auch wenn y>x , da dann der Rest von Modulo die ganze Zahl selbst ist
            }
            return x;
    }

    public void shorten(){
        int Teiler = ggT(zaehler, nenner);
        zaehler = zaehler/Teiler;
        nenner = nenner/Teiler;

    }
    public boolean hasSameValueAs(Bruch b){
        int Zaehler1 = this.zaehler;
        int Zaehler2 = b.zaehler;
        int Nenner1 = this.nenner;
        int Nenner2 = b.nenner;

        int Teiler1 = ggT(Zaehler1,Nenner1);
        int Teiler2 = ggT(Zaehler2,Nenner2);

        Zaehler1 = Zaehler1/Teiler1;
        Zaehler2 = Zaehler2/Teiler2;
        Nenner1 = Nenner1/Teiler1;
        Nenner2 = Nenner2/Teiler2;

        if(Nenner1 == Nenner2 && Zaehler1 == Zaehler2){
            return true;
        }
        return false;
    }
}
