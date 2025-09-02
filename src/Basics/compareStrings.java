package Basics;

public class compareStrings {
    public static void main(String[] args) {
        String str1 = "abcd";
        String str2 = "ABCD";
        if (str1.equals(str2)){
            System.out.println(str1 +" and "+ str2);
            System.out.println("Strings are equal.");
        }
        else {
            System.out.println(str1 +" and "+ str2);
            System.out.println("Strings are not equal.");
        }

        if(str1.equalsIgnoreCase(str2)){
            System.out.println("Strings are equal using equalsIgnoreCase");
        }
        else{
            System.out.println("Strings are not equal using equalsIgnoreCase.");
        }

        int result = str1.compareTo(str2);
        if(result == 0){
            System.out.println("Strings are equal using compareTo");
        }
        else {
            System.out.println("Strings are not equal using compareTo");
        }
    }
}

