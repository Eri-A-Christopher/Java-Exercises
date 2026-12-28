//Program: Chapter 13 Programming Project - Implementing a custom Rational class
//Program Description: The primary purpose of this project is to implement a new custom Rational Class that features new internal logic when compared to the
//initial custom Rational class but could otherwise be used by programs using the initial custom class without those programs noticing any changes at all. This
//was accomplished by changing the internal representation for the rational number to feature a long array instead of individual long variables along with making
//use of Java's BigInteger class to significantly increase performance for GCD calculations and try (try being the operative term) making the <type>Value() methods
//return meaningful values a little more frequently.
//Inputs: inputs are primarily received from the test program as randomly generated numbers. This class should work with any valid typed input
//Outputs: the console, however like with inputs that's just the test and the intention is for this class to be used with any desired I/O combination

import java.math.BigInteger; //Import BigInteger for faster gcd calculations
import java.util.Random;     //Import the Random class to test many values

public class Chap13PP_Christopher { //Beginning of public level class to contain main method

   public static void main(String[] args) { //begining of Main method for the Rational test program
      
      final byte ARRAY_SIZE = 2;             //Initialize final byte constant ARRAY_SIZE for all long[] arrays
      
      Random longGenerator = new Random();   //Initialize a new Random object named longGenerator for randomly generating numerators and denominators
      
      Rational rational1 = new Rational();   //Initialize a new default Rational object rational1
      Rational rational2 = new Rational();   //Initialize a new default Rational object rational2
      
      long[] rationalArray1 = new long[ARRAY_SIZE];   //Initialize a new long[] array rationalArray1 to hold the arguments for rational1's constructors
      long[] rationalArray2 = new long[ARRAY_SIZE];   //Initialize a new long[] array rationalArray to hold the arguments for rational2's constructors
      
      for(int testNumber = 1; testNumber <= 100; testNumber++) { //For loop that runs the test an arbitrary number of times with random numbers
         
         //the primary reason for introducing a limit to these randomized long values is so that the operations (+,-,*,/) don't return overflowed values
         
         rationalArray1[0] = longGenerator.nextLong(100000000);   //assign the first numerator with a random long between 1 and 100000000 (one hundred million)
         rationalArray1[1] = longGenerator.nextLong(100000000);   //assign the first denominator with a random long between 1 and 100000000 (one hundred million)
         rationalArray2[0] = longGenerator.nextLong(100000000);   //assign the second numerator with a random long between 1 and 100000000 (one hundred million)
         rationalArray2[1] = longGenerator.nextLong(100000000);   //assign the second denominator with a random long between 1 and 100000000 (one hundred million)
         
         rational1 = new Rational(rationalArray1); //Assign rational1 with a new Rational object using rationalArray1 as constructor arguments
         rational2 = new Rational(rationalArray2); //Assign rational2 with a new Rational object using rationalArray2 as constructor arguments
         
         System.out.println("!!!! BEGINNING OF TEST #" + testNumber + " !!!!\n"); //Outputs which overall loop the test is on as test#
         
         System.out.println("    GCD test #" + testNumber + "\n    ----------------------------------------");                                                            //output GCD test number
         System.out.println("        The greatest common divisor for " + rationalArray1[0] + " and " + rationalArray1[1] + " is " + Rational.gcd(rationalArray1) + "\n"); //find the greatest common divisor between two random long values and an extra new line
         
         System.out.println("    Initialization, getNumerator(), getDenominator() test suite #" + testNumber + "\n    ----------------------------------------");         //Output the init/getter method test number
         System.out.println("        The first Rational is: " + rational1 + " and its numerator is " + rational1.getNumerator() + "\n        The second Rational is: " + rational2 + " and its denominator is " + rational1.getDenominator() + "\n"); //test the toString methods as well as the getNumerator and getDenominator methods and output to cosnole and an extra new line
         
         System.out.println("    Addition, Subtraction, Multiplication, and Division test suite #" + testNumber + "\n    ----------------------------------------"); //output the current operations test number
         System.out.println("        " + rational1 + " + " + rational2 + " = " + rational1.add(rational2));                //Output a test of the add() function rational1 + rational2
         System.out.println("        " + rational1 + " - " + rational2 + " = " + rational1.subtract(rational2));           //Output a test of the subtract() function rational1 - rational2
         System.out.println("        " + rational1 + " * " + rational2 + " = " + rational1.multiply(rational2));           //Output a test of the multiply() function rational1 * rational2
         System.out.println("        " + rational1 + " / " + rational2 + " = " + rational1.divide(rational2) + "\n");      //Output a test of the divide() function rational1 / rational2 and an extra new line
         
         System.out.println("    <type>Value() test suite #" + testNumber + "\n    ----------------------------------------"); //Output the <type>Value() method test number
         System.out.println("        rational1.intValue() test #" + testNumber + " - " + rational1.intValue());                //Output a test of the intValue() method for rational1
         System.out.println("        rational1.floatValue() test #" + testNumber + " - " + rational1.floatValue());            //Output a test of the floatValue() method for rational1
         System.out.println("        rational1.doubleValue() test #" + testNumber + " - " + rational1.doubleValue());          //Output a test of the doubleValue() method for rational1
         System.out.println("        rational1.intValue () test #" + testNumber + " - " + rational1.longValue() + "\n");       //Output a test of the longValue() method for rational1
         
         System.out.println("    equals() and compareTo() test suit #" + testNumber + "\n    ----------------------------------------");                                               //Output the compareTo() and equals() test number
         System.out.println("        rational1.equals(rational2) test #" + testNumber + ".1 : " + rational1 + " = " + rational2 + " is " + rational1.equals(rational2));               //Output a test of rational1 = rational2
         System.out.println("        rational1.compareTo(rational2) test #" + testNumber + ".1: " + rational1 + " " + compareToChar(rational1.compareTo(rational2)) + " " + rational2); //Output a test of rational1.compareTo(rational2)
         System.out.println("        rational2.compareTo(rational1) test #" + testNumber + " : " + rational2 + " " + compareToChar(rational2.compareTo(rational1)) + " " + rational1); //Output a test of rational2.compareTo(rational1)
         System.out.println("        Setting rational1 = rational2 to check consistency for equals and compareTo returning 0");                                                        //Output that the line rational1 = rational2; will be executed
         rational1 = rational2;
         System.out.println("        rational1.equals(rational2) test #" + testNumber + ".2 : " + rational1 + " = " + rational2 + " is " + rational1.equals(rational2));        //Output one last test to ensure it returns true for equal values
         System.out.println("        rational1.compareTo(rational2) test #" + testNumber + ".2: " + rational1 + " " + compareToChar(rational1.compareTo(rational2)) + " " + rational2 + "\n"); //Output a test of rational1.compareTo(rational2)
         
         System.out.println("!!!! END OF TEST #" + testNumber + " !!!!\n");   //output designating the end of this loop
         
      }
      
      
      
      
      
   }

   public static char compareToChar(int n) { //I just whipped this up so the tests displayed <, > , and = contextually
   
      char c = ' ';        //Initialized char c as the space character
      
      if(n == 1) {         //if n is 1
         c = '>';          //return the 'greater than' symbol
      }
      else if (n == 0) {   //if n is 0
         c = '=';          //return the 'equals' symbol
      }
      else {               //Otherwise, if n is -1
         c = '<';          //return the 'less than' symbol
      }
      
      return c;            //return the newly assigned character
      
   }

}

class Rational extends Number implements Comparable<Rational> { //Beginning of custom Rational implementation

   private long[] r = new long[2]; //Initialize new private long array r with two entries for the numerator[0] and denominator[1]
   
   public Rational() { //Default constructor for Rational object
      this.r[0] = 0;      //Call argumented constructor for Rational object with default 0/1
      this.r[1] = 1;       
   }
   
   public Rational(long[] r) {                        //argumented constructor for a long array as an initial argument
      long gcd = gcd(r);                              //Initialize new reference variable gcd using this class' gcd methodd
      this.r[0] = (r[1] > 0L ? 1L : -1L) * r[0] / gcd;   //reduce the numerator based on the GCD 
      this.r[1] = Math.abs(r[1]) / gcd;               //reduce the denominator based on the GCD
   }
   
   public static long gcd(long[] r) {   //Static method for computing the greatest common divisor
      BigInteger n = new BigInteger(r[0] + ""); //Initialize new BigInteger with numerator
      BigInteger d = new BigInteger(r[1] + ""); //Initialize new BigInteger with denominator
      BigInteger gcd = n.gcd(d);           //Initialize new BigInteger gcd with the greatest common divisor of n and d
      
      return gcd.longValue();             //return gcd to caller

   } 
   
   public long getNumerator() {  //Getter method for numerator
      return r[0];               //return 0th index element from long array r
   }
   
   public long getDenominator() { //Getter method for denominator
      return r[1];                //return 1st index element from long array r
   }
   
   public Rational add(Rational r) {   //method for adding two Rationals
      
      long[] q = new long[2];                                                 //create new long array as a placeholder for the ensuing operations
      q[0] = this.r[0] * r.getDenominator() + this.r[1] * r.getNumerator();   //assign the temp numerator with first-numerator * second-denominator + second-numerator * first-denominator
      q[1] = this.r[1] * r.getDenominator();                                  //assign the temp denominator with first-denominator * second-denominator
   
      return new Rational(q);          //create a new Rational object with temporary long array q as its constructor arg
  
   }
   
   public Rational subtract(Rational r) { //Beginning of subtract method for subtracting one Rational from another
      
      long[] q = new long[2];                                                 //create new long array as a placeholder for the ensuing operations
      q[0] = this.r[0] * r.getDenominator() - this.r[1] * r.getNumerator();   //assign the temp numerator with first-numerator * second-denominator - second-numerator * first-denominator
      q[1] = this.r[1] * r.getDenominator();                                  //assign the temp denominator with first-denominator * second-denominator
      
      return new Rational(q);          //create a new Rational object with temporary long array q as its constructor arg
   
   }
   
   public Rational multiply(Rational r) { //Beginning of multiply method for multiplying two rationals
      
      long[] q = new long[2];                //create new long array as a placeholder for the ensuing operations
      q[0] = this.r[0] * r.getNumerator();   //Assign the temporary numerator with first-numerator * second-numerator
      q[1] = this.r[1] * r.getDenominator(); //Assign the temporary denominator with first-denominator * second-denominator
      
      return new Rational(q);          //create a new Rational object with temporary long array q as its constructor arg
   
   }
   
   public Rational divide(Rational r) {   //Beginning of divide method for dividing two rationals
   
      long[] q = new long[2];                //create new long array as a placeholder for the ensuing operations
      q[0] = this.r[0] * r.getDenominator(); //Assign the temporary numerator with first-numerator * second-denominator
      q[1] = this.r[1] * r.getNumerator();   //Assign the temporary denominator with first-denominator * second-numerator
      
      return new Rational(q);          //create a new Rational object with temporary long array q as its constructor arg
   }
   
   @Override
   public String toString() { //Overridden toString method for displaying the rational as an appropriately formatted string.
      if(r[1] == 1) {            //If the denominator is equal to 1
         return r[0] + "";       //Simply return the numerator as a string representation
      }
      else {                        //Otherwise
         return r[0] + "/" + r[1];  //return the Rational as a string representation "numerator/denominator"
      }
   }
   
   @Override
   public boolean equals(Object other) {  //Overridden method equals from the Object class, tests Rationals for equality
      if ((this.subtract((Rational)(other))).getNumerator() == 0) {  //If the input object downcast as a Rational object minus subtracted from this rational is equal to 0
         return true;                                                //then the objects are equal return true
      }
      else {                        //Otherwise,
         return false;              //the objects are not equal return false
      }
   }
   
   @Override
   public int intValue() {    //Override the intValue method in the Number class
      return (int)doubleValue(); //return doubleValue() cast as an integer
   }
   
   @Override
   public float floatValue() {   //Override the floatValue method in the Number class
      return (float)doubleValue();//return doubleValue() cast as a single precision floating point number
   }
   
   @Override
   public double doubleValue() { //Override the doubleValue method in the Number class
      
      BigInteger n = new BigInteger(this.r[0] + "");
      BigInteger d = new BigInteger(this.r[1] + "");
      
      return (n.doubleValue() / d.doubleValue());  //return the numerator of this times a double 1.0 literal divided by this Rational's numerator (this casts the result as double)
   }
   
   @Override
   public long longValue() {  //Override the longValue method in the Number class
      return (long)doubleValue();   //return the doubleValue() cast as a long integer
   }
   
   @Override
   public int compareTo(Rational r) {  //override the compareTo method in the Comparable<Rational> interface
      if (this.subtract(r).getNumerator() > 0) {   //if this.rational.subtract(thatrational) is greater than 0
         return 1;                                 //return 1 to signify this.
      }
      else if (this.equals(r) == true){   //Otherwise, if this rational equals the input rational
         return 0;                        //return 0 to stay consistent with .equals()
      }
      else { //Otherwise if this.rational.subtract(thatrational) is less than 0
         return -1;                       //return -1 to signify this
      }
      
   }

}