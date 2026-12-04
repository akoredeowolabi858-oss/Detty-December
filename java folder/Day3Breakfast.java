import java.util.Arrays;

public class Day3Breakfast{
    public static void main(String[] args){
        String text = ("i love  to programming");

        System.out.println(Arrays.toString(SpiltString(text)));
    }


    public static String[] SpiltString(String word){

        String[] result = new String[5];
        result[0] = "";
        int wordIndex = 0;

        for(int index = 0; index < word.length(); index++){
            if(word.charAt(index) == ' '){
                wordIndex++;
                result[wordIndex] = "";
            } else {
                result[wordIndex] += word.charAt(index);
            }
        }

        return result;
    }
}

