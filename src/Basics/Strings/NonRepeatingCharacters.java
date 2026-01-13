package Basics.Strings;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class NonRepeatingCharacters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        //keep only alphabets using stringBuilder
        StringBuilder onlyAlphabets = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (Character.isLetter(ch)) {  //check if it's an alphabet
                onlyAlphabets.append(ch);
            }
        }
        String filtered = onlyAlphabets.toString();
        Map<Character, Integer> freq = new HashMap<>();
        for (char ch : filtered.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }
        StringBuilder result = new StringBuilder();
        for (char ch : filtered.toCharArray()) {
            if(freq.get(ch) == 1) {
                result.append(ch);
            }
        }
        System.out.println(result.toString());
    }
}


















