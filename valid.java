import java.util.*;
public class main{
    public static void main(String[] args){
        String s="[{()}]";
        List<Character> list=new ArrayList<>();
     for(int i=0;i<s.length();i++){
           if(s.charAt(i)=='[' ||s.charAt(i)=='{'|| s.charAt(i)=='(' ){
            list.add(i);
           }
           else{
            if(list.pop(i)!='[' || list.pop(i)!='}'||list.pop(i)!=')'){
                System.out.println(false);
            }
           }
            
                       
            }
           }

     }
    
