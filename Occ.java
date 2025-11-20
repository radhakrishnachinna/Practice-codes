public class Occ {
    public static void main(String[]args){
        int []arr= {1,2,3,3,4};
        System.out.print(occurence(arr,3).toString());
    }
    public static int[] occurence(int[] arr, int val){
        int [] occe=new int[2];
        int j=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==val) {
                
                occe[j++]=i;
            }
        }
        return occe;
    } 
    
}
