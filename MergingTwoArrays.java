import java.util.Arrays;

public class MergingTwoArrays {
    public static void main(String []args){
        int[] arr2= {2,6,8,9};
        int []arr1={1,3,4,7};
        int n= arr2.length+arr1.length;
        int []arr= {2,6,8,9,1,3,4,7};
        
        
        while(n>0){
            int i=0;
            int j=n;
            while(j<arr.length){
                if(arr1[i]>arr2[j]) {
                    int temp= arr1[i];
                    arr1[i]=arr2[j];
                    arr2[j]=temp;
                }
                i++;
                j=i+n;
            }
            n= n/2;
        }
        System.out.print(Arrays.toString(arr));


    }
    
    
}
