import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ArraysQue {
    public static void main(String[] args){

        int[] arr = {23,34,2,3,4,5,67,2,3,2,2};
        int val = 2;
        int k = 0;

        for(int i = 0; i<arr.length;i++){
            if(arr[i]!=val){
                arr[k++]=arr[i];
            }
        }
        System.out.println(k);

        int[] arr1 = {1,2,3,4};
        int[][] arrOfArray  = {{1,0},{-3,1},{-4,0},{2,3}};
        int sum = 0;
        for(int i =0 ; i<arr1.length;i++){
            if(arr[i]%2==0){
                sum = sum +arr1[i];
            }
        }
        int[] result = new int[arrOfArray.length];
        for(int i = 0; i<arrOfArray.length;i++){
            int index = arrOfArray[i][1];
            int val1 = arrOfArray[i][0];
            if(arr1[index]%2==0){
                sum -=arr1[index];
            }
            arr1[index] +=val1;
            if(arr1[index]%2==0){
                sum +=arr1[index];
            }
            result[i] = sum;
        }
        System.out.println(Arrays.toString(result));


        int[] arr2 = {2,3,4,0,4,0,5,0,6,0,7};
        int k1 = 0;
        for(int i = 0; i<arr2.length;i++){
            if(arr2[i]!=0){
                arr2[k1++]=arr2[i];
            }
        }
        while(k<arr2.length){
            arr2[k++] = 0;
        }
        System.out.println(Arrays.toString(arr2));

        int[] arr3  = {1,2,4,6,7,8};
        int n = 8;
        Arrays.sort(arr3);
        Set<Integer> set = new HashSet<>();
        for(int i = 0; i<arr3.length;i++){
            set.add(arr3[i]);
        }
        for(int i = 1; i<=n;i++){
            if(set.add(i)){
                System.out.println(i);
            }
        }
    }
}
