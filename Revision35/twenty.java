package Revision35;

public class twenty {
    public static void main(String[] args) {
        String str = "Gudiya  @#&123  ";
        System.out.println(charTrav(str));
    }
    static String charTrav(String str){
        if (str==null) {
            return "Invalid input";
        }
         String lowerStr = str.toLowerCase();
        int countVowel = 0;
        int countConst = 0;
        int countNumber = 0;
        int countSpace = 0;
        int countSpecialChar = 0;
        for (int i = 0; i < lowerStr.length(); i++) {
            char ch = lowerStr.charAt(i);
            if (ch >= '0' && ch<= '9') {
                countNumber++;
            }
            if (ch == ' ') {
                countSpace++;
            }
            if (ch == '@' || ch == '#' || ch == '$' || ch == '%' || ch == '&') {
                countSpecialChar++;
            }
            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    countVowel++;
                }
                else{
                    countConst++;
                }
            }
        }
        return "Vowels: " + countVowel +", Consonants: " + countConst +", Numbers: " +countNumber +", Spaces: " +countSpace +" , Special characters: " +countSpecialChar; 

    }
}
