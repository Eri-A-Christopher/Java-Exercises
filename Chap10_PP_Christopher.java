public class Chap10_PP_Christopher {

   public static void main(String[] args) {
   
      char[] c = new char[6];
      c[0] = 's';
      c[1] = 't';
      c[2] = 'r';
      c[3] = 'i';
      c[4] = 'n';
      c[5] = 'G';
      
      MyString1 s = new MyString1(c);
      MyString1 sub = s.substring(2,5);
      MyString1 low = s.toLowerCase();
      MyString1 valueOfTest;
      
      System.out.println("The 4th character of strinG is: " + s.charAt(3));
      
      System.out.print("toLowerCase(\"strinG\") is: ");
      
      for(int i = 0; i < low.length(); i++) {
         System.out.print(low.charAt(i));
      }
      System.out.println();
      
      System.out.print("The substring from the 2nd to 5th index (exclusive) is: ");
      
      for(int i = 0; i < sub.length(); i++){
         System.out.print(sub.charAt(i));
      }
      System.out.println();
      
      System.out.println("\"string\".equals(\"strinG\") is: " + s.equals(s));
      
      System.out.println("\"string\".equals(\"strinG\") is: " + sub.equals(s));
   
      valueOfTest = MyString1.valueOf(123456);
      System.out.print("The integer value of 123456 as a string is: \"");
      for(int i = 0; i < valueOfTest.length(); i++) {
         System.out.print(valueOfTest.charAt(i));
      }
      System.out.println("\"");
   }

}


class MyString1 {

   private char[] chars;
   
   public MyString1(char[] chars) {
      this.chars = chars;
   }
   
   public char charAt(int index) {
      return chars[index];
   }
   
   public int length() {
      return chars.length;
   }
   
   public MyString1 substring(int begin, int end) {
      
      char[] substringChars = new char[end - begin + 1];
      MyString1 substring;
      int index;
      
      for (index = begin; index < end; index++) {
         
         substringChars[index - begin] = chars[index];
      
      }
      
      return new MyString1(substringChars);
      
   }
   
   public MyString1 toLowerCase() {
   
      int index;
      char[] lowerChars = new char[length()];
      MyString1 lowerCaseString;
            
      for (index = 0; index < length(); index++) {
         lowerChars[index] = Character.toLowerCase(chars[index]);
         
      }
      
      return new MyString1(lowerChars);
   
   }
   
   
   
   public boolean equals(MyString1 s) {
      
      int index;
      
      for(index = 0; index < length(); index++) {
      
         if(this.length() != s.length() || (int)(this.chars[index] - s.chars[index]) != 0) {
      
            return false;
         }

      }
      
      return true;      
      
   }
   
   public static MyString1 valueOf(int i) {
      
      MyString1 intString;
      
      char[] valueChars;
      int base = 10;
      int index = 0;
      int digits = 1;
      int j;
      
      while ( i != i % base) {
         digits++;
         base *= 10;
      }
      
      valueChars = new char[digits];
      
      base = 10;
      
      while(digits > 0) {
         
         valueChars[digits - 1] = (char)((i % base) + 48);
         
         i = i / base;
         index--;
         digits--;
      }
      
      return new MyString1(valueChars);
   
   
   }
   
      public static void main(String[] args) {
   
      char[] c = new char[6];
      c[0] = 's';
      c[1] = 't';
      c[2] = 'r';
      c[3] = 'i';
      c[4] = 'n';
      c[5] = 'G';
      
      MyString1 s = new MyString1(c);
      MyString1 sub = s.substring(2,5);
      MyString1 low = s.toLowerCase();
      MyString1 valueOfTest;
      
      System.out.println("The 4th character of strinG is: " + s.charAt(3));
      
      System.out.print("toLowerCase(\"strinG\") is: ");
      
      for(int i = 0; i < low.length(); i++) {
         System.out.print(low.charAt(i));
      }
      System.out.println();
      
      System.out.print("The substring from the 2nd to 5th index (exclusive) is: ");
      
      for(int i = 0; i < sub.length(); i++){
         System.out.print(sub.charAt(i));
      }
      System.out.println();
      
      System.out.println("\"string\".equals(\"strinG\") is: " + s.equals(s));
      
      System.out.println("\"string\".equals(\"strinG\") is: " + sub.equals(s));
   
      valueOfTest = MyString1.valueOf(123456);
      System.out.print("The integer value of 123456 as a string is: \"");
      for(int i = 0; i < valueOfTest.length(); i++) {
         System.out.print(valueOfTest.charAt(i));
      }
      System.out.println("\"");
   }
   
   

}

/*class MyString2 {

   private String s;
   
   public MyString2(String s) {
      this.s = s;
   }   

   public int compare(String s) {
      
   }
   
   public MyString2 substring(int begin) {
   
   }
   
   public MyString2 toUpperCase() {
   
   }
   
   public char[] toChars() {
   
   }
   
   public static MyString2 valueOf(boolean b) {
   
   }

}*/