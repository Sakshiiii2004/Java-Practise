package Basics;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

public class reverseUsingStack {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter a String: ");
        String str = reader.readLine();
        Stack<Character> st = new Stack<>();
        for(int i = 0; i < str.length(); i++){
            st.push(str.charAt(i));
        }
        String reversed = "";
        while(!st.isEmpty()){
            reversed += st.pop();
        }
        System.out.println("Reversed string: "+reversed);
    }
}
