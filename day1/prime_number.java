import java.util.*;
public class prime_number {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Number");
        int n=sc.nextInt();

        for(int i=2;i<=n/2;i++){
            if(n%i==0){
                 System.out.println("This is not a prime number "+n);
                 return;
            }
        }
        System.out.println("This is  prime number");
        
        
    }
}
