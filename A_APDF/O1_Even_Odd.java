package A_APDF;
import java.util.*;

public class O1_Even_Odd {
    public static void main(String argsP[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
        
        while(true){
            int number = sc.nextInt();
            if(number%2==0){
                System.out.println("The number "+number+" is Even.");
            }else{
                System.out.println("The number "+number+" is Odd.");
            }
            sc.close();
        }
        
    }
    
}
