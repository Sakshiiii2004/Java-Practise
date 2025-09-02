package Basics;

public class removeLeadingZeros {
    public static void main(String[] args) {
        String str = "0098765";
        int i =0;
        while(i < str.length()  && str.charAt(i) == '0' ){
            i++;
        }
        String result = (i==str.length() ? "0" : str.substring(i));
        System.out.println("Original: "+str);
        System.out.println("Without leading zeros: "+result);

    }
}