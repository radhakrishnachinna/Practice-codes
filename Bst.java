public class Bst {
    public static void main(String []args){
        int [] arr= {1,3,5,5,5,6,9};
        int val=5;
        int[] result=binary(arr,val);
        for(int i:result){
            System.out.println(i);
        }
       
    }
    public static int[] binary(int[] arr,int val){
        int left= leftbound(arr,val);
        int right= Rightbound(arr,val);
        int []res= {left,right};
        return res;
        
    }
    public static int leftbound(int []arr, int val){
        int start=0;
        int end= arr.length-1;
        int index=-1;
        
        while(start<=end){
           int  mid=(start+end)/2;
            if(val==arr[mid]){
                index =mid;
                end=mid-1;
            }
            else if(val<arr[mid]) end= mid-1;
            else start = mid+1;
        }
        return index;
    }
     public static int Rightbound(int []arr, int val){
        int start=0;
        int end= arr.length-1;
        int index=-1;
        
        while(start<=end){
           int  mid= (start+end)/2;
            if(val==arr[mid]){
                index =mid;
                start=mid+1;
            }
            else if(val<arr[mid]) end= mid-1;
            else start = mid+1;
        }
        return index;
    }
    
    
}
