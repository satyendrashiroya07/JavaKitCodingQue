import java.util.*;


class GcdOfArray{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int arr[] = new int[n];
        for(int i=0;i<n;i++)
            arr[i] = sc.nextInt();

        int res = gcdOfArray(n,arr);
        System.out.println(res);
    }
    static int gcdOfArray(int n,int arr[]){
        int f = 0;
        Arrays.sort(arr);
        for(int i=1;i<arr.length;i++){
            if(arr[i]%arr[0]!=0){
                f = -1;
                break;
            }else{
                f = 1;
            }
        }
        if(f==1){
            return arr[0];
        }else{
            for(int i=1;i<arr.length;i++){
                if(arr[i]%arr[0]!=0) {
                    arr[i] = arr[i]%arr[0];
                }
            }
            return gcdOfArray(n, arr);
        }
    }
}