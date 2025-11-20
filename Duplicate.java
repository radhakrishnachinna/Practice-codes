import java.util.*;
public class Duplicate {
    public static void main(String []args){
        int[]arr= {1,2,3,4,5,3,2,1};
        Set <Integer> set= new HashSet<>();
        Set <Integer> dup= new HashSet<>();
        for(int i=0;i<arr.length;i++){
            if(!set.add(i)) dup.add(i);
        }
        for(int j: dup){
        System.out.print(j+",");
        }
        
    }
    public static void duplicate(int[]arr){
        
    }
}
