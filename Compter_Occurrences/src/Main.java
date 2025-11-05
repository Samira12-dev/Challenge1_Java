import java.util.Scanner;
public class Main {
        public static void main(String[] args) {
            int [] tableau = {2, 3, 2, 5, 3};
            HashMap<Integer, Integer> compteur = new HashMap<>();
            for (int nombre : tableau) {
                if (compteur.containsKey(nombre)) {
                    compteur.put(nombre, compteur.get(nombre) + 1);
                } else {
                    compteur.put(nombre, 1);
                }
            }
            System.out.println(compteur);
        }


}