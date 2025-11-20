public class frequency {
    public static void main(String[] args){
        int count =0;
        String stent = "The hello world The";
        String sel = "";
        String ans = "";
        String sel2 = "";
        int i=0;int j=0;
        for(i=0;i<stent.length();i++){
            if(stent.charAt(i)!=' '){
                i++;
                sel+=stent.charAt(i);  
                break;
            }
        }
        for(int j=i+1;j<stent.length();j++){
            if(stent.charAt(j)!=' '){
                j++;
                sel2+=stent.charAt(j);
               break;
            }
        }
        if(sel.equals(sel2)){
            count+=1;
        }
        if(count>0){
            ans=sel;
        }
    }
}
