import java.util.Scanner;
public class Main{
//    method for afficher menu
    static double sold =0;
 //    int choix =0;
     static void Menu(){
         {
             System.out.println("1. Consulter le solde ");
             System.out.println("2. Depot");
             System.out.println("3.Retrait");
             System.out.println("4. Quiter");
         }
     }
//   consulter sold
    static void Consult_sold(){
              System.out.println("votre sold est "+ sold +"$");
    }
    //Depot
    static void Depot(){
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter le montant :");
        sold += sc.nextInt();
        System.out.println("Dépôt effectué avec succès");
        System.out.println("Total sold :"+sold);
    }
    // Retrait
    static void Retrait(){
        Scanner retrait = new Scanner(System.in);
        System.out.println("Entrez le montant à retirer :");
        double x = retrait.nextDouble();
        sold -= x;
        if(sold > x || sold == x){
            System.out.println("Retrait effectué avec succès");
            System.out.println("Total sold :" + sold);
        }else{
            System.out.println("Error check your total sold");
        }

    }
    // quitter
    static void Quiter(){
         System.out.println("Merci et au revoir");
         System.exit(0);
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int userinput =0;
      while (userinput != 4) {
          Menu();

          System.out.println("Enter votre choix :");
           userinput = input.nextInt();
          switch (userinput) {
              case 1:
                  Consult_sold();
                  break;
              case 2:
                  Depot();
                  break;
              case 3:
                  Retrait();
                  break;
              case 4:
                  Quiter();
                  break;


          }
      }
         input.close();
    }
}