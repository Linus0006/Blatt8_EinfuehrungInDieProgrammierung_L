package h1;

public class H1_main {
    static void main(String[] args) {

        Bruch a1 = new Bruch(0, 8);
        Bruch a2 = new Bruch(2, 2);
        System.out.println(a1.hasSameValueAs(a2));

        a2.shorten();
        System.out.println("SHorten:"+ a2.zaehler+"       "+a2.nenner);


    }
}
