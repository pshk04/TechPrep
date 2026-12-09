import java.nio.charset.StandardCharsets;
import java.util.*;

public class String_Enode_Decode {

    public Map<String, List<String>> encodedMap;

    public String_Enode_Decode(){
        this.encodedMap = new HashMap<>();
    }

    public String encode(List<String> strs) {
        StringBuilder givenString = new StringBuilder();
        String encodedString = "";

        for(String word : strs){
            givenString.append(word);
        }
        encodedString = Base64.getEncoder().encodeToString(givenString.toString().getBytes(StandardCharsets.UTF_8));
        this.encodedMap.put(encodedString, strs);

        return encodedString;
    }

    public List<String> decode(String s) {

        List<String> decodedStringsList = new ArrayList<>();
        List<String> originalWordsList = this.encodedMap.get(s);

        for(String word : originalWordsList){
            decodedStringsList.add(word);
        }

        return decodedStringsList;
    }

    public static void main(String[] args) {
        String_Enode_Decode enodeDecode = new String_Enode_Decode();
        List<String> wordsList = new ArrayList<>();
        wordsList.add("tech");
        wordsList.add("prep");
        wordsList.add("is");
        wordsList.add("op");

        System.out.println(enodeDecode.encode(wordsList));
        System.out.println(enodeDecode.decode("dGVjaHByZXBpc29w"));

        wordsList = new ArrayList<>();
        wordsList.add("");
        wordsList.add("");
        wordsList.add("");

        System.out.println(enodeDecode.encode(wordsList));
        System.out.println(enodeDecode.decode(""));
    }

}
