import java.util.*;
public class reverse_number {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");

        int n=sc.nextInt();
        int prev=n;
        int res=0;
        while(n>0){
            int r=n%10;
             res=res*10+r;
             n=n/10;

        }
        System.out.println(prev+"Reverse number is=> "+res);
        
        
    }
}
