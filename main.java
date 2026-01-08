/* QUESTION
Java's System.out.printf function can be used to print formatted output. The purpose of this exercise is to test your understanding of formatting output using printf.

To get you started, a portion of the solution is provided for you in the editor; you must format and print the input to complete the solution.

Input Format

Every line of input will contain a String followed by an integer.
Each String will have a maximum of  alphabetic characters, and each integer will be in the inclusive range from  to .

Output Format

In each line of output there should be two columns:
The first column contains the String and is left justified using exactly  characters.
The second column contains the integer, expressed in exactly  digits; if the original input has less than three digits, you must pad your output's leading digits with zeroes.

Sample Input

java 100
cpp 65
python 50
Sample Output

================================
java           100 
cpp            065 
python         050 
================================

Explanation

Each String is left-justified with trailing whitespace through the first  characters. The leading digit of the integer is the  character, and each integer that was less than  digits now has leading zeroes.

ANSWER IS DOWN BELOW IN CODE
*/

import java.io.*;  // Import Java's input/output library for system I/O operations
import java.util.*;  // Import Java's utility library for Scanner and other tools

public class Solution {
    // Main class declaration - filename must be Solution.java

    public static void main(String[] args) {
        /* Entry point of the program. Execution starts here.
           Read input from STDIN. Print output to STDOUT. */
        
        Scanner sc = new Scanner (System.in);  // Create Scanner object to read keyboard input
        
        System.out.println("================================");  // Print header border line
        
        for(int i = 0; i < 3; i++)  // Loop exactly 3 times to process 3 input pairs
        {
            String s = sc.next();  // Read next string token (word) from input
            int x = sc.nextInt();  // Read next integer from input
            System.out.printf("%-15s%03d\n", s, x);  // Print formatted output:
                                                     // %-15s = string left-aligned in 15-char width
                                                     // %03d = integer padded to 3 digits with leading zeros
        }
        
        System.out.println("================================");  // Print footer border line

    }  // End of main method
}  // End of Solution class
