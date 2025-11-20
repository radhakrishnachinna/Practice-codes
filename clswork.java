import java.util.*;
public class clswork {
    public static void main (String []args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        //happynumber(num);
        //prime(num);

    }
    public static void happynumber(int num){
        int sum=0;
        while(num!=0){
            sum+=(num%10)*(num%10);
            num = num/10;

            if(num==0){
                if(sum<=9){
                    System.out.println((sum==1)? "Happy number":"not a happy number");
                }
                else{
                num=sum;
                sum=0;
                }
            
            }
            

        }
    }

    public static  void prime(int n){
        int i =2;
        for(;i<=n;i++) if(n%i==0)break;
        System.out.println((i==n)?"prime":"not prime");
    }
    
}
