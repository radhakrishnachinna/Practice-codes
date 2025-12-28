import java.util.Scanner;
public class Pat2 {
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        int n= sc.nextInt();
        int k=1;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i<=n/2){
                    if(i+j>=n/2 && j<n/2){
                        System.out.print(k+" "); 
                        k++;            
                    }
                    else if(j-i<=n/2 && j>=n/2){
                        k=k-1;
                        System.out.print(k+" ");
                    }
                    else System.out.print("  ");
                }
                else{
                k--;
                if(i-j>=n/2 && j<=n/2){
                    System.out.print(k+" ");
                    k++;
                }
                else if(j>=n/2 && i+j>=n-1){
                    k--;
                    System.out.print(k+" ");
                 }
                else System.out.print("  ");
            }
            
        }
        System.out.println("");
    }
    
}
}
