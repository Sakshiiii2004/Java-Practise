package Basics;

public class compareLexicographically {
    public static void main(String[] args) {
        String str1 = "pqrs";
        String str2 = "abcd";
        int result = str1.compareTo(str2);
        if(result == 0) {
            System.out.println("Strings are lexicographically equal.");
        }
        else if(result < 0){
            System.out.println("\""+str1 + "\" is lexicographically smaller than \""+str2+"\".");
        }else{
            System.out.println("\""+str1+"\"is lexicographically greater than \""+str2+"\".");
        }
    }
}


