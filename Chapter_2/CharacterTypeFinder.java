/*Any character is entered through the keyboard, write a
program to determine whether the character entered is a
capital letter, a small case letter, a digit or a special symbol.
The following table shows the range of ASCII values for
various characters.
Characters ASCII Values
A – Z
a – z
0 – 9
special symbols
65 – 90
97 – 122
48 – 57
 0 - 47, 58 - 64, 91 - 96, 123 - 127 */



import java.util.Scanner;

class CharacterTypeFinder {
public static void main(String[] args) {
 
Scanner scanner = new Scanner(System.in);
        
System.out.print("Enter any character: ");

char ascii = scanner.next().charAt(0);
//int ascii = (int) ch;

if (ascii >= 65 && ascii <= 90) 
System.out.println(ascii + " is a capital letter in between A to Z");
       
else if (ascii >= 97 && ascii <= 122) 
System.out.println(ascii + " is a small case letter in between a to z");

else if (ascii >= 48 && ascii <= 57) 
System.out.println(ascii + " is a digit in between 0 to 9");
        
else if ((ascii >= 0 && ascii <= 47) || (ascii >= 58 && ascii <= 64) || 
         (ascii >= 91 && ascii <= 96) || (ascii >= 123 && ascii <= 127)) 
    System.out.println(ascii + " is a Special Symbol.");

else 
    System.out.println(ascii + " is outside the standard 0-127 ASCII range.");      
}
}