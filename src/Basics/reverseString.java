package Basics;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class reverseString {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter a String: ");
        String str = reader.readLine();
        String reversed = "";
        for(int i = str.length()-1; i >= 0; i--){
            reversed +=  str.charAt(i);
        }
        System.out.println("Reversed String: "+reversed);
    }
}
