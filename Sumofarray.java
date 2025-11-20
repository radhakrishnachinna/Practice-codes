public class Sumofarray {
    public static void main(String[]args){
        int [] arr= {1,2,3,4,4,5};

       // System.out.print(sumofa(arr));
        //System.out.println(maxi(arr));
    }
    public static  int  sumofa (int[] arr){
        int sum=0;
        for(int i:arr) sum+=i;
        return sum;
    }
    public static int maxi(int []arr){
        int secnd=arr[0];
        int maxy=arr[0];
        for(int i:arr){
            if(maxy<i) maxy=i;
        }
        for(int j:arr) if(secnd<j && j!=maxy) secnd=j;
        return secnd;
    }
    
}
