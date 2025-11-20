public class Spiralmatrix {
    public static void main(String[]args){
        int [][] arr= new int [][]{};
        

    }
    public static void printSprial(int[][] matrix){
        if(matrix== null || matrix.length==0) return ;
        int top=0;
        int left=0;
        int bottom= matrix.length-1;
        int right= matrix[0].length-1;
        while(top<=bottom || left<=right){
            for(int i=left ;i<=right;i++){
                System.out.print(matrix[top][i]+" ");
                
            }
            top++;
            for(int i=top;i<=bottom;i++){
                System.out.print(matrix[i][right]+" ");
            }
            right++;

            if(top<=bottom)
        }
    }
    
}
