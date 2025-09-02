package Basics;

import java.util.LinkedHashMap;
import java.util.Map;

public class stringFrequency {
    public static void main(String[] args) {
        String str = "aabbccdd";
        Map<Character,Integer> mp = new LinkedHashMap<>();
        for(char ch : str.toCharArray()) {
            mp.put(ch,mp.getOrDefault(ch,0)+1);
        }
        for(Map.Entry<Character,Integer> entry : mp.entrySet()){
            System.out.print(entry.getKey()+"-"+entry.getValue()+" ");
        }

    }
}
