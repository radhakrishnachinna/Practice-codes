import java.util.Arrays;

public class Cycle {
    public static void main(String []args){
        int[]arr= {1,2,3,4,5};
         
        System.out.println(rotate(arr,1));


    }
    public static String rotate(int []arr, int k){
        int n= arr.length;
        k=k%n;
        int i=0;
        while(k>0){
            int temp= arr[n-1];
            for(int j=arr.length-1;j>0;j--){
                arr[j]=arr[j-1];

            }
            arr[0]=temp;
            k--;

        }
        return Arrays.toString(arr);
    }
}
