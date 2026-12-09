public class ReverseWordsInAString {

    public static void main(String[] args) {
        String[] sentences = {
                "Let's take LeetCode contest",
                "God Ding"
        };

        for(String sentence : sentences){
            System.out.println(reverseWords(sentence));
        }
    }

    public static String reverseWords(String s) {
        String[] words = s.split(" ");

        for(int i = 0 ; i < words.length; i++){
            words[i] = reverseString(words[i].toCharArray());
        }

        return String.join(" ", words);
    }


    public static String reverseString(char[] s) {
        int first = 0, last = s.length - 1;

        while(first < last){
            char temp = s[first];
            s[first] = s[last];
            s[last] = temp;
            first++;
            last--;
        }

        return String.valueOf(s);
    }
}
