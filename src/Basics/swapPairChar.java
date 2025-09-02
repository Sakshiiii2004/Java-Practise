package Basics;

public class swapPairChar {
    public static void main(String[] args) {
        String str = "abcd";
        char[] ch = new char[str.length()];
        for(int i=0; i < str.length(); i++){
            ch[i] = str.charAt(i);
        }
        char temp = ch[0];
        ch[0] = ch[2];
        ch[2] = temp;
        String swappedStr = "";
        for(int i=0; i<str.length(); i++){
            swappedStr += ch[i];
        }

//        StringBuilder sb = new StringBuilder(str);
//        char tem = sb.charAt(0);
//        sb.setCharAt(0, sb.charAt(2));
//        sb.setCharAt(2, tem);
//        System.out.println("After swapping: "+sb.toString());

        System.out.println("Original String: "+str);
        System.out.println("Swapped String is "+swappedStr);
    }
}
