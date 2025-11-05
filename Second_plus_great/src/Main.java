import java.util.Scanner;
public class Main{
    public static void main(String[] args){
    int [] plusGreat =  {10,20,12,7};
      int firstMax= Integer.MIN_VALUE;
      int secondMax= Integer.MAX_VALUE;
      for(int num:plusGreat){
          if(num>firstMax){
             secondMax = firstMax ;
             firstMax = num;
          }else if(num> secondMax && num != firstMax){
                secondMax = num;
          }
      }
      System.out.println(" Deuxième plus grand "+secondMax);
      //System.out.println(secondMax);
    }
}