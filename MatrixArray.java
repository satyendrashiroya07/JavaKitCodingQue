import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MatrixArray {
    public static void main(String[] args){

        int[][] arr = {{1,2,3},{4,5,6},{7,8,9}};
        int n = 3;
        int[][] arr1 = new int[3][3];
        //1 2 3    3 2 1
        //4 5 6
        //7 8 9

        //output
        //7 4 1     7 4 7
        //8 5 2     2
        //9 6 3     1

        List<Integer> ll = new ArrayList<>();
        List<Integer> lll = new ArrayList<>();
        for(int i = 0; i<n;i++){
            for(int j = 0; j<n ; j++){
                ll.add(arr[n-1-j][i]);
                lll.add(arr[i][n-1-j]);
            }
        }
        System.out.println(ll);
        int k = 0;
        int l = 0;

        for(int i = 0; i<n;i++){
            for(int j = 0; j<n;j++){
                arr[i][j] = ll.get(k++);
                arr1[i][j] = lll.get(l++);
            }
        }
        System.out.println(Arrays.deepToString(arr));
        System.out.println(Arrays.deepToString(arr1));
    }
}
