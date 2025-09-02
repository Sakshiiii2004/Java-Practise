package Basics.Capgemini;

import java.util.Scanner;

public class simplifyForm {
    public static String encode(String str){
        StringBuilder result = new StringBuilder();
        if(str==null || str.isEmpty()) {
            return "";
        }
        int count = 1;
        for(int i=1; i <= str.length(); i++){
            if(i < str.length() && str.charAt(i) == str.charAt(i-1)){
                count++;
            }
            else {
                result.append(str.charAt(i-1));
                if(count > 1){
                    result.append(count);
                }
                count = 1;
            }
        }
        return result.toString();
    }
    public static void main(String[] args) {
        String str = "aaabbbccc";
        System.out.println(encode(str));

    }
}
