package Searching;

public class LastIndexOfACharacter {

    public static void main(String[] args) {
        String[] words = { "programming", "Banana"};
        String[] targets = {"g", "b"};

        for(int i = 0 ; i < words.length; i++){
            System.out.println(lastIndexOfCharacter(words[i], targets[i]));
        }
    }

    public static int lastIndexOfCharacter(String s, String target) {
        int length = s.length();
        int lastOccurenceOfATarget = 0;
        boolean targetFound = false;

        for(int i = length - 1; i >= 0; i--){
            if(target.equals(s.charAt(i)+"")){
                lastOccurenceOfATarget = i;
                targetFound = true;
                break;
            }
        }
        if(targetFound){
            return lastOccurenceOfATarget;
        }
        return -1;
    }
}
