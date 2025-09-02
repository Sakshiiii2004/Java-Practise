package Basics;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class firstLetterOfWord {
    public static void main(String[] args) {
        System.out.println("using regex: ");
        String str = "All is well.";
        System.out.println("First Letters are: ");
        Pattern pattern = Pattern.compile("\\b\\w");
        Matcher matcher = pattern.matcher(str);
        while(matcher.find()){
            System.out.print(matcher.group()+" "+" ");
        }
        System.out.println();
        System.out.println("----------");
        System.out.println("Using simple logic: ");
        String str1 = "All is Well.";
        boolean isStart = true;
        System.out.println("First characters: ");
        for(int i=0; i < str1.length(); i++){
            char ch = str1.charAt(i);
            if(isStart && ch != ' '){
                System.out.print(ch+" ");
                isStart = false;
            }
            if(ch ==' '){
                isStart = true;
            }
        }
    }
}
