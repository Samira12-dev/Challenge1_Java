import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner revirseNum= new Scanner(System.in);
        System.out.println("donner a nombre");
        int number =revirseNum.nextInt();
        for(int i=number;i>=0;i--){
           System.out.println(i);
        }
    }
}

