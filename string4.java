public class string4 {
public static void main(String[] args){
    String str="the world is the world";
    String word="";
    for(int i=0;i<str.length();i++){
        while(str.charAt(i)!=' '){
            word+=str.charAt(i);
            i++;
        }
        String str2="";
        for(int j=i+1;j<=i+word.length();j++){
            while(str.charAt(j)!=' '){
                str2+=str.charAt(j);
                j++;
            }
            if(str2.equals(word)){
                count+=1;
            }
        System.out.println(word + " " + count);
        return;
    }}
}
    
}
