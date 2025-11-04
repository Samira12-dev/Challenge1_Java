import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main (String[] args){
        Scanner test = new Scanner (System.in);

         System.out.println("entre votre nom :");
        String nom= test.nextLine();
        System.out.println("bonjour  " +nom);
         test.close();
    }
}