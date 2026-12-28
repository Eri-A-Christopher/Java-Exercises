import java.util.ArrayList;
import java.util.Stack;
import java.util.Scanner;
import java.lang.StringBuilder;

public class Chap20PP_Christopher {

   public static void main(String[] args) {
   
      String s = "(9 + (8 + 4)) * 4 * ( 4 - 2 )";
      StringBuilder b = new StringBuilder(s);
      trimSpaces(b);
      s = infixToPostfix(b.toString());

      
      System.out.println(b + " " + s);
      s = b.toString();
      stackTest(s);         
   }
   
   public static void stackTest(String s) {
   
      StringBuilder b = new StringBuilder(s);
      StringBuilder n = new StringBuilder();
      Stack<Character> opstack = new Stack<Character>();
      
      System.out.println(b);
      
      while(b.length() > 0) {
      
         if(b.charAt(0) == '+' | b.charAt(0) == '-' | b.charAt(0) == '*' | b.charAt(0) == '/') {
            if(opstack.empty() || opstack.peek() == '/') {
               opstack.push(b.charAt(0));
            }
         }
         else if(b.charAt(0) == ')') {
            break;
         }
         else if(b.charAt(0) != '('){ 
            n.append(b.charAt(0));
         }
         b.deleteCharAt(0);
         
      
      }
      while(!opstack.empty()) {
         n.append(opstack.pop());
      }
      if (b.length() > 0) {
      
      }
      
      System.out.println(n);
   
   }
   
   public static String infixToPostfix(String s) {
   
      return "AAAAAAHHHHH";
   }
   
   public static StringBuilder trimSpaces(StringBuilder s) {
   
      for(int i = 0; i < s.length(); i++) {
         if(s.charAt(i) == ' ') {
            s.replace(i, i+1, "");
         }
      }
      
      return s;
   }
   

}