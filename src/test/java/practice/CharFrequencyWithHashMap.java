package practice;
import java.util.HashMap;

public class CharFrequencyWithHashMap {
    public static void main(String[] args) {
        String text = "sabeer";
        HashMap<Character, Integer> charCountMap = new HashMap<>();

        // Step 1: Count the occurrences of each character
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i); // Get each character from the string
            // If the character is already in the map, increase its count
            charCountMap.put(ch, charCountMap.getOrDefault(ch, 0) + 1);
        }

        // Step 2: Print each character's count
        for (char ch : charCountMap.keySet()) {
        	if(charCountMap.get(ch)>1) {
        		System.out.print(ch+" ");
           // System.out.println("Character '" + ch + "' occurs " + charCountMap.get(ch) + " times.");
        	}
        }
    }
}
