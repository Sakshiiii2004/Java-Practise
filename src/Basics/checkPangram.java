package Basics;

import java.util.Scanner;

public class checkPangram {
    public static boolean isPangram(String str){
        str = str.toLowerCase();
        boolean[] alphabet = new boolean[26];
        for(int i=0; i <str.length(); i++) {
            char ch = str.charAt(i);
            if(ch >= 'a' && ch <= 'z'){
                alphabet[ch - 'a'] = true;
            }
        }
        for(int i=0; i < 26; i++){
            if(!alphabet[i]){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String str = "The quick brown fox jumps over the lazy dog.";
        String str1 = "sakshi";
        boolean result = isPangram(str1);
        System.out.println(str1);
        System.out.println("isPangram ? "+result);


    }
}
