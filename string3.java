public class string3 {
    public static void main(String[]args){
        String str="rad723";
        
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)<'0'||str.charAt(i)>'9'){
                System.out.print("string does not contains only digits");
                break;
                
            }
            if(i==str.length()-1){
                System.out.print("contains only digits");
            }
        }
    }
    
}
