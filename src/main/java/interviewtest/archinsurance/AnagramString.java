package interviewtest.archinsurance;

import java.util.HashMap;
import java.util.Map;

public class AnagramString {

    private boolean isAnagram(String s1, String s2) {
        if (s1.length() != s2.length())
            return false;

        Map<Character, Integer> dataMap = new HashMap<>();
        for (int i=0; i<s1.length(); i++)
            dataMap.put(s1.charAt(i), dataMap.getOrDefault(s1.charAt(i),0)+1);
        System.out.println(dataMap);

        for (int i=0; i<s2.length(); i++)
            dataMap.put(s2.charAt(i), dataMap.getOrDefault(s2.charAt(i),0)-1);
        System.out.println(dataMap);

        for(Map.Entry<Character, Integer> e:dataMap.entrySet())
            if (e.getValue() != 0)
                return false;

        return true;
    }

    public static void main(String[] args) {
        AnagramString anagramString = new AnagramString();
        System.out.println(anagramString.isAnagram("abba", "baba"));
        System.out.println(anagramString.isAnagram("cat", "mat"));
        //System.out.println(anagramString.isAnagram("nitin","nitin"));
    }
}
