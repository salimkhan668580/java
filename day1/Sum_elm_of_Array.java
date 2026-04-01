public class Sum_elm_of_Array {
    public static void main(String[] args) {
        int[] arr={2,4,5,7,8,9,3};
        int[] even = new int[arr.length];
        int e=0;
        int[] odd=new int[arr.length];
        int o=0;
        for(int i=0;i<7;i++){
            if(arr[i]%2==0){
                even[e]=arr[i];
                e++;
            }else{
                odd[o]=arr[i];
                o++;


            }
        }
   System.out.println("========even element is ===========");
        for(int i=0;i<even.length;i++){

            System.out.print(even[i]+",");
        }
        System.out.println();
           System.out.println("========Odd element is ===========");
        for(int i=0;i<odd.length;i++){

            System.out.print(odd[i]);
        }
   

    }
    
}
