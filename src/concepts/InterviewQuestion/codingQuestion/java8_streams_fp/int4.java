package concepts.InterviewQuestion.codingQuestion.java8_streams_fp;

import java.util.Arrays;
import java.util.List;
import java.util.StringJoiner;
import java.util.stream.Collectors;

/*
4. **String Joiner:** Convert a list of strings into a single comma-separated string,
    wrapped in brackets `[ ]`, ignoring empty strings.
 */
public class int4 {
    public static void stringJoiner(){
        List<String> list = Arrays.asList("apple","","banana", "mango","");
        StringJoiner sj = new StringJoiner(",", "[","]");
        for(String str : list){
            if(!str.isEmpty()){
                sj.add(str);
            }
        }
        System.out.println(sj.toString());
    }
    public static void stringJoinerUsingStream(){
        List<String> list = Arrays.asList("apple","","banana", "mango","");
        String result = list.stream()
                .filter(s-> !s.isEmpty())
                .collect(Collectors.joining(",", "[", "]"));
        System.out.println("stringJoinerUsingStream -->" + result);

    }

    public static void main(String[] args) {
        stringJoiner();
        stringJoinerUsingStream();
    }
}
