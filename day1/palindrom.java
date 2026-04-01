import java.util.*;
public class palindrom {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        int org=0;
       int prev=n;
       while(n>0){
        int r=n%10;
        org=org*10+r;
        n=n/10;
       }

       if(prev==org){
        System.out.println("This number is palindrom");
       }else{
        System.out.println("This number is not a palindrom");
       }

        
    }
    
}
