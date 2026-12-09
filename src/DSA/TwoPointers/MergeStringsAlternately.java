public class MergeStringsAlternately {

    public static void main(String[] args) {
        String[] words1 = {"abc", "ab"};
        String[] words2 = {"pqr", "pqrs"};

        for(int i = 0 ; i < words1.length; i++){
            System.out.println(mergeAlternately(words1[i], words2[i]));
        }
    }

    public static String mergeAlternately(String word1, String word2) {
        int firstWordPointer = 0, secondWordPointer = 0;
        StringBuilder result = new StringBuilder();

        while(firstWordPointer < word1.length() && secondWordPointer < word2.length()){
            result.append(word1.charAt(firstWordPointer));
            result.append(word2.charAt(secondWordPointer));
            firstWordPointer++;
            secondWordPointer++;
        }

        if(firstWordPointer == word1.length() && secondWordPointer < word2.length()){
            result.append(word2.substring(secondWordPointer));
        } else if (secondWordPointer == word2.length() && firstWordPointer < word1.length()) {
            result.append(word1.substring(firstWordPointer));
        }

        return result.toString();
    }
}
