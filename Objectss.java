import java.util.*;

public class Objectss {
    private int numberOfBeetsSold;
    private int costPricePerBeet;
    private int sellingPricePerBeet;

    public Objectss(int numberOfBeetsSold, int costPricePerBeet, int sellingPricePerBeet){
        this.numberOfBeetsSold = numberOfBeetsSold;
        this.costPricePerBeet = costPricePerBeet;
        this.sellingPricePerBeet = sellingPricePerBeet;
    }

    public int Profit(){
        return (sellingPricePerBeet - costPricePerBeet) * numberOfBeetsSold;

    }

    static String chessGrandmaster(String[] x) {

        int w = 0;
        int l = 0;
        for(String s: x){
            if(x.equals("Loss")){
                l++;
            }
            else{
                w++;
            }
        }
        if(w>=5){
            return "Grand Master";
        }
        else if(w>0){
            return "International Master";
        }
        else {
            return "Master";
        }
    }


    public static String addSpaces(String words[]) {
        if(words==null){
            return null;
        }
        StringBuilder bf = new StringBuilder();
        for(String s: words){
            bf.append(s);
            bf.append(" ");
        }
        String st = bf.toString().trim();
        return st;
    }

    static String indexCapitalisation(String s, int[] ind) {
        StringBuilder bf = new StringBuilder(s);
        for(int i: ind){
            if(bf.length()>=i) {
                bf.replace(i,i+1,String.valueOf(bf.charAt(i)).toUpperCase());
            }
        }
        return bf.toString();
    }

    public static String createPhoneNumber(int[] a) {
        StringBuilder bf = new StringBuilder();
        for(int i: a){
            bf.append(String.valueOf(i));
        }
        return bf.toString();
    }


    public static void main(String args[]) {
        int numberOfBeetsSold = 2;
        int costPricePerBeet = 3;
        int sellingPricePerBeet = 4;
        Objectss obj = new Objectss(numberOfBeetsSold, costPricePerBeet, sellingPricePerBeet);
        assert obj.Profit() == 2 : "Expect 2 for (2,3,4)";
        System.out.println("All test cases in main function passed");


        String str1 = chessGrandmaster(new String[] { "Loss", "Loss", "Loss" });
        String str2 = chessGrandmaster(new String[] { "Win", "Win", "Win" });
        String str3 = chessGrandmaster(new String[] { "Win", "Win", "Win", "Win", "Win" });

        System.out.println(str1+" "+ str2+" "+str3);



        String[] arr = { "Hello", "World" };
        String str4 = addSpaces(arr);
        arr = new String[0];
        String str5 = addSpaces(arr);
        System.out.println(str4.equals("Hello World"));
        System.out.println(str5.equals(""));

        arr = new String[2];


        System.out.println(str4+" "+str5);

        System.out.println(indexCapitalisation("index capitalization", new int[] { 0, 6, 85 }));
    }
}