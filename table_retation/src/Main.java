import java.util.Scanner;
public class Main{
    public static void main (String[] args){
        int[] tab = {1, 2, 3, 4, 5};
        int dernier = tab[tab.length - 1];
        for (int i = tab.length - 1; i > 0; i--) {
            tab[i] = tab[i - 1];
        }
        tab[0] = dernier;
        System.out.print("Tableau après rotation : [");
        for (int i = 0; i < tab.length; i++) {
            System.out.print(tab[i]);
            if (i < tab.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
}

