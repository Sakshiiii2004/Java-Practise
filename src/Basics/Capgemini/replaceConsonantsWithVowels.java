package Basics.Capgemini;
//Given a string with lowercase english alphabets. the task is to replace all the consonants
// in the string with the nearest vowels. If a consonant is near to two vowels then replace
// it with the one that comes first in english alphabets. Vowels already present in the string
// must be left as it is.
public class replaceConsonantsWithVowels {
    public static String replacewithNearestVowel(String s){
        StringBuilder sb = new StringBuilder();
        for(char ch : s.toCharArray()){
            if(isVowel(ch)){
                sb.append(ch);
            }
            else{
                sb.append(nearestVowel(ch));
            }

        }
        return sb.toString();
    }
    public static boolean isVowel(char ch){
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }
    public static char nearestVowel(char ch){
        if (ch <= 'c') return 'a';
        if (ch <= 'g') return 'e';
        if(ch <= 'l') return 'i';
        if(ch <= 'r') return 'o';
        return 'u';
    }

    public static void main(String[] args) {
        String s = "codebashers";
        System.out.println(replacewithNearestVowel(s));
    }


}
