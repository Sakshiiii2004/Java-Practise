package Basics;

import java.util.Arrays;

public class sortString {
    public static void main(String[] args) {
        String str = "java";
        char[] chars = str.toCharArray();
        Arrays.sort(chars);
        String sorted = new String(chars);
        System.out.println("original string: "+str);
        System.out.println("Sorted string: "+sorted);

    }
}
