//Program: Chapter 18 Programming Project - Binary/Hexadecimal Converter Featuring Recursive Functions
//Program Description: This program is fairly straightforward and simply prompts the user with whether they would like to convert either a binary number to a hexadecimal number or vice versa.
//After the conversion is chosen the user is then prompted to enter their desired number until it is a valid number of that type (an exception is thrown if it is invalid and they must try again).
//The program will then display the input number, the intermediary decimal conversion, and then the appropriate converted number based on the user's initial input.
//Inputs: The keyboard through use of a Scanner object with the System.in stream for I/O
//Outputs: The java console, though it would be relatively easy to output this as a .txt file.

import java.util.Scanner;
import java.util.InputMismatchException;
import java.lang.NumberFormatException;
import java.lang.StringBuffer;

public class Chap18PP_Christopher {

   public static void main(String[] args) {
      
      Scanner keyboardInput = new Scanner(System.in);
      boolean exitProgram = false;
      
      do {
         System.out.println(conversionPrompt(keyboardInput));
         exitProgram = exitPrompt(keyboardInput);
      } while(exitProgram == false);      
   }
   
   public static boolean exitPrompt(Scanner keyboardInput) {
   
      int userChoice = 0;
      boolean isExit = true;
      
      System.out.println("Would you like to convert another number?\nEnter 1 to continue \n   or 2 to exit the program.");
      

      while(userChoice != 1 | userChoice != 2) {
         try {
            userChoice = keyboardInput.nextInt();
         }
         catch (InputMismatchException e) {
            System.out.println("Error: please enter a whole number.");
            keyboardInput.next();
            userChoice = 0;
            continue;
         }
         finally {
            if(userChoice == 1) {
               isExit = false;
               break;
            }
            else if (userChoice == 2) {
               isExit = true;
               break;
            }
         }
      }
      
      return isExit;
   }
   
   public static String conversionPrompt(Scanner keyboardInput) {
      
      int userChoice = 0;
      boolean validConversionString = false;
      String userInput;
      int userInputDecimal;
      String convertedString = "";
      
      System.out.print("Would you like to convert a decimal, hexadecimal, or binary number?\n(1) Decimal to binary conversion\n(2) Decimal to hexadecimal conversion\n(3) Binary to decimal conversion\n(4) Hexadecimal to binary conversion\n(5) Exit Progam");
      
      
      
      while(userChoice != 1 | userChoice != 2 ) {
         try {
            userChoice = keyboardInput.nextInt();
         }
         catch (InputMismatchException e) {
            System.out.println("Error: please enter a whole number.");
            keyboardInput.next();
            userChoice = 0;
            continue;
         }
         finally {
            
            //keyboardInput.next();
            
            if(userChoice == 1) {
               while(validConversionString == false){
                  System.out.println("Please input your decimal number and press enter.");
                  try {
                     keyboardInput.nextLine();
                     userInput = keyboardInput.nextLine();
                     System.out.println(userInput);
                     Integer.parseInt(userInput, 10);
                     convertedString = BaseConverter.dec2Bin(Integer.parseInt(userInput, 10));
                     validConversionString = true;
                     continue;
                  }
                  catch(NumberFormatException e) {
                     System.out.println("Error: please enter a valid decimal string only containing {0,1,2,3,4,5,6,7,8,9}");
                     userInput = "";
                     continue;
                  } 
               }
            }
            else if(userChoice == 2) {
               while(validConversionString == false){
                  System.out.println("Please input your decimal number and press enter.");
                  try {
                     keyboardInput.nextLine();
                     userInput = keyboardInput.nextLine();
                     Integer.parseInt(userInput, 10);
                     convertedString = BaseConverter.dec2Hex(Integer.parseInt(userInput, 10));
                     validConversionString = true;
                     continue;
                  }
                  catch(NumberFormatException e) {
                     System.out.println("Error: please enter a valid decimal string only containing {0,1,2,3,4,5,6,7,8,9}");
                     userInput = "";
                     continue;
                  } 
               }
            }
            else if(userChoice == 3) {
               while(validConversionString == false){
                  System.out.println("Please input your binary number and press enter.");
                  try {
                     keyboardInput.nextLine();
                     userInput = keyboardInput.nextLine();
                     Integer.parseInt(userInput, 2);
                     convertedString = BaseConverter.bin2Dec(userInput);
                     validConversionString = true;
                     continue;
                  }
                  catch(NumberFormatException e) {
                     System.out.println("Error: please enter a valid binary string only containing {0,1}");
                     userInput = "";
                     continue;
                  } 
               }
            }
            else if(userChoice == 4) {
               while(validConversionString == false){
                  System.out.println("Please input your hexadecimal number and press enter.");
                  try {
                     keyboardInput.nextLine();
                     userInput = keyboardInput.nextLine();
                     System.out.println(userInput);
                     Integer.parseInt(userInput, 16);
                     convertedString = BaseConverter.hex2dec(userInput) + "";
                     validConversionString = true;
                     continue;
                  }
                  catch(NumberFormatException e) {
                     System.out.println("Error: please enter a valid binary string only containing {0,1}");
                     userInput = "";
                     continue;
                  } 
               }
            }
            else if (userChoice == 5) {
               return "EXIT";
            }
            else {
            System.out.println("Error: enter a valid menu option.");
            continue;
            }
            
         }
         break;
      }
      System.out.println(userInput + "\n" + convertedString);
      return convertedString;
   }

}

class BaseConverter { //Decided to group the conversion methods into a Stateless class again

   public static String dec2Bin(int value) {
      
      StringBuffer binaryString = new StringBuffer();
      
      binaryString = binaryString.insert(0, value % 2 + "");
      
      if(value / 2 > 0) {
         binaryString.insert(0, dec2Bin(value / 2));
      }
      
      return binaryString.toString();
      
   }
   
   public static String dec2Hex(int value) {
      StringBuffer hexString = new StringBuffer();
      
      hexString = hexString.insert(0, dec2HexChar(value % 16));
      
      if(value / 16 > 0) {
         hexString.insert(0, dec2Hex(value / 16));
      }
      
      return hexString.toString();
   }
   
   public static int bin2Dec(String binaryString) {
      
    int length = binaryString.length();
    
    if (length == 0) {
      return 0;
    }
    
    String currentDigit = binaryString.substring(0,1);
    String remainingDigits = binaryString.substring(1);
    
    return Integer.parseInt(currentDigit) * (int)Math.pow(2, length - 1) + bin2Dec(remainingDigits);  
      
   }
   
   public static int hex2Dec(String hexString) {
    
    int length = hexString.length();
    
    if (length == 0) {
      return 0;
    }
    
    String currentDigit = hexString.substring(0,1);
    String remainingDigits = hexString.substring(1);
    
    return Integer.parseInt(currentDigit, 16) * (int)Math.pow(16, length - 1) + hex2Dec(remainingDigits);  
   }
   
   private static char dec2HexChar(int value) {
      if(value < 10) {
         return (char)(value + '0');
      }
      else {
         return (char)(value + '7');
      } 
   }

}