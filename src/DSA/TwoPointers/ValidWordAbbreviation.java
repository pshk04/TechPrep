public class ValidWordAbbreviation {

    public static void main(String[] args) {
        String[] words = { //"internationalization", "apple", "substitution", "substitution", "substitution", "a",
                "substitution"
        };

        String[] abbrs = { //"i12iz4n", "a2e", "s55n", "sub4u4", "s010n","2",
                "12"
        };

        for(int i = 0 ; i < words.length; i++){
            System.out.println(validWordAbbreviation(words[i], abbrs[i]));
        }
    }

    public static boolean validWordAbbreviation(String word, String abbr) {

        StringBuilder digit = new StringBuilder("0");
        int abbrIndex = 0, wordIndex = 0;
        boolean isLeadingZero = true;

        while(abbrIndex < abbr.length() && wordIndex < word.length()){

            while(abbrIndex < abbr.length() && Character.isDigit(abbr.charAt(abbrIndex))){
                if(abbr.charAt(abbrIndex) == '0' && isLeadingZero){
                    return false;
                }else{
                    isLeadingZero = false;
                }
                digit.append(abbr.charAt(abbrIndex));
                abbrIndex++;
            }
//            System.out.println("Digit: "+digit);
            if(Integer.parseInt(digit.toString()) > word.length()){
                return false;
            }
            wordIndex += Integer.parseInt(digit.toString());
            digit = new StringBuilder("0");

            System.out.println(abbrIndex +" "+wordIndex);

            if(abbrIndex >= abbr.length() && wordIndex >= word.length()){
                return true;
            }
            if((abbrIndex >= abbr.length() && wordIndex < word.length()) || (abbrIndex < abbr.length() && wordIndex >= word.length())) {
                return false;
            } else if (abbr.charAt(abbrIndex) != word.charAt(wordIndex)) {
                return false;
            } else{
                abbrIndex++;
                wordIndex++;
            }
        }
        return true;
    }
}
