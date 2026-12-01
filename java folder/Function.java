// using the inbuilt function .toUpperCase()

/*public class Function{
public static void main (String...args){
System.out.println(ToUppercase("the lord is good"));

}
public static String ToUppercase(String name){

return name.toUpperCase();
}

}**/



/* Using inbuilt java function

public class UpperCase {
public static void main(String...args) {
String name = "emeka";
System.out.println(name.toUpperCase());
}
}*/




/* Using my own hardcoded function */


/* Using inbuilt java function

public class UpperCase {
public static void main(String...args) {
String name = "emeka";
System.out.println(name.toUpperCase());
}
}*/




/* Using my own hardcoded function */


import java.util.Scanner;
public class Function {

public static void main(String...args) {

Scanner input = new Scanner(System.in);
System.out .print("Enter any word to to be converted to uppeercase: ");

String userInput = input.nextLine();
System.out.println(upperCase(userInput));
}




public static String upperCase(String name) {

char [] lowerCase = {'a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z',' '};

char [] upperCase = {'A','B','C','D','E','F','G','H','I','J','K','L','M','N','O','P','Q','R','S','T','U','V','W','X','Y','Z',' '};
for(int inputIndex = 0; inputIndex < name.length(); inputIndex++) {
  char inputValue = name.charAt(inputIndex);
  for(int index = 0; index < lowerCase.length; index++) {
    char lowerCaseValue = lowerCase[index];
      if (inputValue == lowerCaseValue) {
        System.out.printf("%s",upperCase[index]);
        }
      else if (inputValue == upperCase[index]) {
        System.out.printf("%s",upperCase[index]);
        }
      }
    }
    return " ";
  }
  }
  
