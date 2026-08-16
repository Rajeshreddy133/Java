public class SpiralMatrix {
    static void printSpiralMatrix(int mat[][]){
        int top=0;
        int bottom=mat.length-1;
        int left=0;
        int right=mat[0].length-1;
        while(top<=bottom && left<=right){
            for(int i=left;i<=right;i++){
                System.out.print(mat[top][i]+" ");
            }
            top++;
            for(int i=top;i<=bottom;i++){
                System.out.print(mat[i][right]+" ");
            }
            right--;
            if(top<=bottom){
                for(int i=right;i>=left;i--){
                    System.out.print(mat[bottom][i]+" ");
                }
                bottom--;
            }
            if(left<=right){
                for(int i=bottom;i>=top;i--){
                    System.out.print(mat[i][left]+" ");
                }
                left++;
            }
        }
    }
    public static void main(String[] args){
        int mat[][]={{3,4,5,6},{5,6,87,8},{45,64,78,56}};
        printSpiralMatrix(mat);
    }
}
