import java.util.Arrays;

public class ReverseStringInPlace {

    public static void main(String[] args) {
        char[][] words = {
                {'h','e','l','l','o'},
                {'H','a','n','n','a','h'}
        };

        for(int i = 0 ; i < words.length; i++){
            System.out.println(Arrays.toString(reverseString(words[i])));
        }
    }

    public static char[] reverseString(char[] s) {
        int first = 0, last = s.length - 1;

        while(first < last){
            char temp = s[first];
            s[first] = s[last];
            s[last] = temp;
            first++;
            last--;
        }

        return s;
    }
}
