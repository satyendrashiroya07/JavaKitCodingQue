import static java.lang.Math.abs;

public class BasicQue {
    public static void main(String[] args){

        int n = 91;
        int n1 = 122;
        int n2 = 1635;
        int n3 = 8;
        System.out.println(checkPrime(n));
        System.out.println(checkPalimDrom(n1));
        System.out.println(checkArmastrongNo(n2));
        System.out.println(getFiboncciNo(n3));
        System.out.println(GCD(12,18));
        System.out.println(LCM(12,18));
        System.out.println(fact(5));
    }
    private static boolean checkPrime(int n){
        if(n<=1){
            return false;
        }
        for(int i = 2; i<n;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }

    private static boolean checkPalimDrom(int n){
        if(n==0){
            return false;
        }
        int n1 = n;
        int sum = 0;
        while(n>0){
            int r = n%10;
            sum = sum*10 + r;
            n = n/10;
        }
        if(sum == n1){
            return true;
        }
        return false;
    }

    private static boolean checkArmastrongNo(int n){
        if(n==0){
            return false;
        }
        int d = getDigit(n);
        int sum = 0;
        int n1 = n;
        while(n>0){
            int r = n%10;
            sum = sum + productDigit(r,d);
            n = n/10;
        }
        if(sum == n1){
            return true;
        }
        return false;
    }

    private static int getDigit(int n){
        int c = 1;
        int n1 = abs(n);
        if(n1<=9){
            return c;
        }
        while(n1>9){
            n1=n1/10;
            c++;
        }
        return c;
    }

    private static int productDigit(int n, int c){
        int sum = 1;
        while(c>0){
            sum = sum*n;
            c--;
        }
        return sum;
    }

    private static int getFiboncciNo(int n){
        //0 1 1 2 3 5 8 13 21 34
        int n1 = 0;
        int n2 = 1;
        int temp = 0;
        for(int i = 0;i<n-2;i++){
            temp = n1 + n2;
            n1 = n2;
            n2 = temp;
        }
        return temp;
    }

    private static int GCD(int a, int b){
        if(b>a && b%a==0){
            return a;
        }
        return GCD(b%a,a);
    }

    private static int LCM(int a, int b){
        return a*b/GCD(a,b);
    }

    private static int fact(int n){
        if(n == 1){
            return n;
        }
        return fact(n-1)*n;
    }
}
