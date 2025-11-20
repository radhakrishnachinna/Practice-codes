public class Primefactor {
    public static void main(String[]args){
    int[]arr={666,124,12,127};
    for(int num:arr){
        int sum_of_num=0;
        int temp=num;
        int dup=num;
        int sum_of_prime=0;
        int sum=0;
        for(int i=2;i<=temp;i++){
            
            if(temp%i==0){
                temp= temp/i;
                int temp2=i;
                //System.out.println("Prime factor: " + temp2);
                while(temp2!=0){
                    sum+=temp2%10;
                    temp2=temp2/10;
                    
                }
                i=1;
            }
            sum_of_prime=sum;
        }
        while(dup!=0){
            sum_of_num+=dup%10;
            dup=dup/10;
        }
       
        if(sum_of_num == sum_of_prime){
            System.out.println("sum of digits prime factors " +sum_of_prime+" it is a smith");
        }
        else{
            System.out.println("sum of digits of prime factors "+sum_of_prime+" it is not a smith");
        }
    }
}
    
}
