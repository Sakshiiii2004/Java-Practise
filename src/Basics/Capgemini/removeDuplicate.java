package Basics.Capgemini;

import java.util.LinkedHashSet;

//Given a string s which may contain lowercase and uppercase characters.the task is to remove all
// duplicates characters from the string and find the resultant string. The order of remaining
// characters in the output should be the same as in the original string.
public class removeDuplicate {
    public static String removeduplicates(String s){
        LinkedHashSet<Character> set = new LinkedHashSet<>();
        for(char ch : s.toCharArray()){
            set.add(ch);
        }
        StringBuilder sb = new StringBuilder();
        for(char ch : set){
            sb.append(ch);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String s = "Hellottoo";
        System.out.println(removeduplicates(s));
    }
}
