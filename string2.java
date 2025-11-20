public class string2 {
    public static void  main(String[] args) {
        String str = "Hello World!";
        StringBuilder empty = new StringBuilder();
        for(int i=0;i<=str.length()-1;i++){
            char ch=str.charAt(i);
            if(ch==' '){
                empty.append('_');    
            }
            else{
                empty.append(ch);
            }
        }
        System.out.println(empty);
    }
    
}

