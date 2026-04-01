
import java.util.*;
public class count_digits {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the digits");
        int n=sc.nextInt();

        int count=0;
        while(n>0){
            int r=n%10;
            count++;
            n=n/10;
        }

        System.out.println("This digit length is=> "+ count);
        
    }
}
