import java.util.Scanner;
import java.util.Random;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//Scanner sc = new Scanner((System.in);
         Scanner input = new Scanner(System.in);
         Random random_num =new Random();
         int num =0;
        int x =  random_num.nextInt(10) +1;
        while(num != x){
            System.out.println("enter  an number  between 1 and 10");
           num = input.nextInt();
            if(num < x){
                System.out.println("Trop petit ! Essayez encore.");
            }else if(num > x){
                System.out.println("Bravo ! Vous avez trouvé.");
            }else{
                System.out.println("you win ");
            }
        }
       input.close();


    }
}
