package concepts.InterviewQuestion.codingQuestion.java8_streams_fp;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

//10. **First Non-Repeated:** Find the first non-repeated character in a string using the Stream API.
public class NonRepeatedCharacter {
    static Character findNonRepeatedCharacterUsingStream(String str){
        Character result = str.chars() // ASCII VALUES "s" --> 115, "w" -->119
                .mapToObj(c-> (char) c)// convert int --> Character [115,119] --> ['s','w'] ab stream ban gayi Stream<Charater>
                .collect(Collectors.groupingBy(
                        Function.identity(),// .collect(grouping) Har character ka frequency count Order preserve karta
                        LinkedHashMap::new, // output map  {s:3,w:1,i:1}
                        Collectors.counting()
                ))
                .entrySet()
                .stream()// Map -> entries stream [s:3,w:1,i:1]
                .filter(e-> e.getValue() ==1) // sirf unique character [w=1,i=1]
                .map(Map.Entry::getKey)//Entry -> character  [w,i]
                .findFirst()// first element pick karta hai
                .orElse(null);
        return result;

    }
    static Character findNonRepeatedCharacter(String str){
        Map<Character, Integer> freqMap = new LinkedHashMap<>();

        //step1 : count frequency
        for(char ch : str.toCharArray()){
            freqMap.put(ch, freqMap.getOrDefault(ch,0) +1);
        }

        //step2 find first non-repeated character
        Character result = null;
        for(Map.Entry<Character,Integer> entry : freqMap.entrySet()){
            if(entry.getValue() ==1){
                result = entry.getKey();
                break;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Character res = findNonRepeatedCharacterUsingStream("swiss");
        System.out.println("findNonRepeatedCharacterUsingStream : " + res);
        Character res1 = findNonRepeatedCharacter("swiss");
        System.out.println("findNonRepeatedCharacter tradition way : " + res1);
    }

}
