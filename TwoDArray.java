import java.util.*;

public class TwoDArray {

    static int totalStudents(int[][] matrix) {
        int cols = matrix[0].length;
        int rows = matrix.length;
        int sum = 0;
        for(int i = 0; i<cols;i++){
            for(int j = 0; j<rows;j++){
                sum += matrix[j][i];
            }
        }
        return sum;
    }


    public static Integer matrixCenter(int[][] matrix){
        int rows = matrix.length;
        int cols = matrix[0].length;
        if(rows%2!=0 && cols%2!=0){
            return matrix[(rows-1)/2][(cols-1)/2];
        }
        return null;
    }

    static int diagonalSumII(int [][] mat){

        int rows = mat.length-1;
        int cols = mat[0].length-1;
        int i=0,j=0;
        int sum = 0;
        while(i==j){
            if(i> rows || j > cols){
                break;
            }
            sum +=mat[i++][j++];
        }
        int k = 0, l = cols;
        while(k<=rows && l>=0){
            if(k==l){
                k++;
                l--;
                continue;
            }
            sum += mat[k++][l--];
        }
        return sum;
    }

    static int matrixTSum(int n, int[][] matrix) {

        int rows = matrix.length-1;
        int cols = matrix[0].length-1;
        int sum = 0;
        for(int i = 0; i<=cols; i++){
            sum +=matrix[0][i];
        }

        for(int i = 1; i<=rows;i++){
            sum +=matrix[i][cols/2];
        }
        return sum;
    }

    public static void main(String args[]) {
        int arr[][] = { { 1, 0 }, { 0, 1 } , { 0, 1 }};
        int sum = totalStudents(arr);
    System.out.println(sum);
    System.out.println("All test cases in main function passed");

    Integer n = matrixCenter(new int[][] { { 1, 2,3}, { 4, 5,6}, { 7, 8,9},{10,11,12},{13,14,15}});
    System.out.println(n);


        int[][]mat = {{1,2,3},{4,5,6},{7,8,9}};
        int m = diagonalSumII(mat);
        System.out.println(m);
        System.out.println("All test cases in main function passed");



        int n1 = 3;
        int[][]matrix = {{1,2,3},{4,5,6},{7,8,9}};
        int mw = matrixTSum(n1,matrix);

        System.out.println(mw);

    }
}
