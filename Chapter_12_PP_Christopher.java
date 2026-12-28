import java.lang.StringBuffer;   //import StringBuffer for editable strings
import java.util.Scanner;        //import Scanner class for user input and string streams
import java.util.Date;           //import Date class to construct session statistics filenames
import java.io.File;             //import File class to create, open, and output .txt files
import java.io.FileWriter;       //import FileWriter class to write the final output to .txt
import java.io.IOException;      //import IOException class as it's needed for file creation
import java.util.Random;

public class Chapter_12_PP_Christopher {

   public static void main(String[] args) {
      
      SessionLog thisSession = new SessionLog();
      
      NumberConverter converter = new NumberConverter(); //Initialize a stateless NumberConverter class named converter
      
      Scanner keyboardInput = new Scanner(System.in);
      
      String userInput;
      StringBuffer sessionEntry = new StringBuffer();
      boolean isHex = false;
      boolean exitProgram = false;
      
      do {
         
         isHex = conversionPrompt(keyboardInput);
         sessionEntry.append(conversionType(isHex));
         userInput = numberPrompt(keyboardInput, isHex);
         sessionEntry.append(userInput + "\n" + converter.toDecimal(userInput, isHex) + "\n" + converter.convert(userInput, isHex) + "\n");
         System.out.println(sessionEntry);
         
      
      } while(exitProgram == false);   
      
      
   }
   
   public static String conversionType(boolean isHex) {
   
      String typeInfo = "Converting ";
      
      if(isHex == false) {
         typeInfo = typeInfo.concat("binary to hexadecimal:\n");
      }
      else {
         typeInfo = typeInfo.concat("hexadecimal to binary:\n");
      }
      
      return typeInfo;
   
   }
   
   public static String numberPrompt(Scanner keyboardInput, boolean isHex) {
      
      System.out.print("Please enter your ");
      if(isHex == false){
         System.out.print("binary number:");
      }
      else{
         System.out.print("hexadecimal number:");
      }
      
      return keyboardInput.nextLine();
      
   }
   
   public static boolean conversionPrompt(Scanner keyboardInput) {
      
      boolean isHex = false;
      String userChoice = " ";
      
      System.out.println("What type of number would you like converted? (Type the corresponding number and hit return) \n(1) Binary\n(2) Hexadecimal");
      
      System.out.println((int)userChoice.charAt(0));
         
      while((int) userChoice.charAt(0) != 49 || (int) userChoice.charAt(0) != 50) {
         //System.out.println("while loop enter");
         userChoice = keyboardInput.nextLine();
         if(userChoice.length() == 0) {
            userChoice = " ";
         }
         if((int)userChoice.charAt(0) == 49) {
            isHex = false;
            break;
         }
         else if ((int)userChoice.charAt(0) == 50) {
            isHex = true;
            break;
         }
         //System.out.println((int)userChoice.charAt(0));
      }
      //System.out.println("while loop exit");
      return isHex;
   }
   
}

class NumberConverter { // I decided to group the numberconversion methods into a stateless class so that the same object would be accessible by multiple classes.

   public static String convert(String numberToConvert, boolean isHex) {
      long decimalRepresentation = toDecimal(numberToConvert, isHex);
      String outputNumber;
      
      if(isHex == true) {
         outputNumber = decToBin(decimalRepresentation);
      }
      else {
         outputNumber = decToHex(decimalRepresentation);
      }
      
      return outputNumber;
   } 

   public static long toDecimal(String numberToConvert, boolean isHex) { 
      
      long decimalRepresentation;
      
      if(isHex == true) {
         decimalRepresentation = hexToDecimal(numberToConvert);
      }
      else {
         decimalRepresentation = binToDecimal(numberToConvert);
      }
      
      return decimalRepresentation;
   
   }
   
   public static long hexToDecimal(String numberToConvert) {
   
      final int BASE = 16;
      int digit = 0;
      long decimalRepresentation = 0;
      StringBuffer numberBuffer = new StringBuffer(numberToConvert);
      numberBuffer.reverse();
      
      while(numberBuffer.length() > 0) {
         decimalRepresentation += hexToDecDigit(numberBuffer.charAt(0)) * Math.pow(BASE, digit);
         numberBuffer.deleteCharAt(0);
         //System.out.println(digit + " " + numberBuffer.length());
         digit++;
      }
      
      return decimalRepresentation;
   
   }
   
   public static int hexToDecDigit(char hexDigit) {
      if((int)hexDigit > 55) {
         return (int)(hexDigit - 55);
      }
      else {
         return (int)(hexDigit - 48);
      }

   }
   
   public static char decToHexDigit(long decValue){
      if(decValue > 9) {
         return (char)(decValue + 55);
      }
      else {
         return (char)(decValue + 48);
      }
   }
   
   public static int bintoDecDigit(char binDigit) {
      return (binDigit == '1')? 1 : 0;   
   }

   static public int binDigitToChar(int binDigit) {
      return (binDigit == 1)? '1' : '0';   
   }   
   
   public static String decToHex(long decimalRepresentation){
   
      final int BASE = 16;
      int digit = 0;
      String binaryRepresentation = "";
      StringBuffer numberBuffer = new StringBuffer(binaryRepresentation);
      
      while(decimalRepresentation > 0) {
         numberBuffer.append(decToHexDigit(decimalRepresentation % BASE));
         decimalRepresentation /= BASE;
         //System.out.println(digit + " " + numberBuffer.length());
         digit++;
      }
      
      numberBuffer.reverse();
      //System.out.println(numberBuffer);
      return numberBuffer.toString();
   
   }
   
   public static long binToDecimal(String numberToConvert) {
   
      final int BASE = 2;
      int digit = 0;
      long decimalRepresentation = 0;
      StringBuffer numberBuffer = new StringBuffer(numberToConvert);
      numberBuffer.reverse();
      
      while(numberBuffer.length() > 0) {
         decimalRepresentation += bintoDecDigit(numberBuffer.charAt(0)) * Math.pow(BASE, digit);
         numberBuffer.deleteCharAt(0);
         //System.out.println(digit + " " + numberBuffer.length());
         digit++;
      }
      
      return decimalRepresentation;
   
   }
      
   public static String decToBin(long decimalRepresentation) {
   
      final int BASE = 2;
      int digit = 0;
      String binaryRepresentation = "";
      StringBuffer numberBuffer = new StringBuffer(binaryRepresentation);
      
      while(decimalRepresentation > 0) {
         numberBuffer.append((char)(decimalRepresentation % BASE + 48));
         decimalRepresentation /= BASE;
         //System.out.println(digit + " " + numberBuffer.length());
         digit++;
      }
      
      numberBuffer.reverse();
      //System.out.println(numberBuffer);
      return numberBuffer.toString();
   
   }

}

class SessionLog {

   private StringBuffer session;
   private File sessionLog;
   private int entryNumber;
   
   public SessionLog() {
      session = new StringBuffer("");
   }
   
   public SessionLog(String firstConversion) {
      session = new StringBuffer(firstConversion);
   }
   
   public void addEntry(String newConversion){
      session.append(newConversion + "\n");
   }
   
   public void outputFile() {
      
      String filename = "Chap_12_Output.txt";
      
      try {
         sessionLog = new File(filename);
         if(sessionLog.createNewFile()) {
            //System.out.println("file created successfully.");
         }
         else {
            //System.out.println("File creation failed. Already exists");
         }
      }
      catch (IOException e) {
         System.out.println("File creation failed. Error.");
         e.printStackTrace();
      }
      
   }

}