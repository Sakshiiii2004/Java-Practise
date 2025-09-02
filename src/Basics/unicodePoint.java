package Basics;

public class unicodePoint {
    public static void main(String[] args) {
        String str = "A😊B";
        int index = 1;
        int codePoint = str.codePointAt(index);
        System.out.println("Character at index "+index+" :"+str.charAt(index));
        System.out.println("unicode code point at index "+index+" :"+codePoint);
        String emoji = new String(Character.toChars(0x1F60A));
        System.out.println("This is a smiley: "+emoji);

        System.out.println("----------");
        for(int i=0; i < str.length(); i++){
            int code = str.codePointAt(i);
            System.out.println("Code for index "+i+" is: "+code+" "+emoji);
        }
    }
}
