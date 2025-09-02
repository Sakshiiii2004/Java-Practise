package Basics.Capgemini;

public class validPalindrome {
    public static void main(String[] args) {
        String str = "racecar";
        String rev = "";
        for(int i = str.length()-1; i > 0; i--){
            rev = rev + str.charAt(i);
        }
        if(str.equals(rev)){
            System.out.println(str+" String is palindrome");
        }
        else{
            System.out.println(str+" String is not palindrome");
        }
    }
}
