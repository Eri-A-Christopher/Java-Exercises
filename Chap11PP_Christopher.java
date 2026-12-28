//Program: Chapter 11 Programing Project - School Database Object Hierarchy
//Program Description: This is a test program testing the implementation of both a class hierarchy for individual people in a school database
//and a custom implementation of the Date object from the java library. The test program initializes an object of each type in an ArrayList of
//the topmost superclass "Person", then iterates through each entry to demonstrate the toString() methods being overriden and dynamically bound.
//Then a couple of those objects are cast from the list to reference variables of the appropriate type to demonstrate some of the subclass methods.
//Inputs: None for the test program other than some hard coded strings, ideally I would want to make a separate program entirely for managing and
//saving/loading the ArrayList to/from files and manipulating entries using the keyboard.  
//Outputs:The JVM console, though once again ideally I'd want this to be viewable on screen as a CSV and saved as a database or something

import java.util.GregorianCalendar; // Import Gregorian Calendar for MyDate objects as recommended in Liang's text
import java.util.Calendar; // Import the general Calender class for accessing state variables
import java.util.ArrayList; // Import the ArrayList class for quick iteration through objects of type Person
import java.util.InputMismatchException; // Import for handling input type mismatches
import java.util.Scanner; // Not used in this code, but a common import for InputMismatchException

class Person { // Beginning of the Person superclass that forms the top of this class hierarchy, presumably for a school database

    private int idNumber; // Initialize reference int variable idNumber to hold the ID number of the entry
    private String name; // Initialize reference String name for the name of the entry
    private String address; // Initialize reference String address for the entry's home address
    private String phoneNumber; // Initialize reference String phoneNumber for the entry's phoneNumber
    private String emailAddress; // Initialize reference String emailAddress for the entry's school e-mail address
    
    public Person() { // Default constructor for object of type Person
        
        this.idNumber = -111111; // assign idNumber with default -111111
        this.name = "unknown"; // assign name with default unknown
        this.address = "unknown"; // assign address with default unknown
        this.phoneNumber = "unknown"; // assign phoneNumber with default unknown
        this.emailAddress = "unknown"; // assign emailAddress with default unknown
    
    }
    
    public Person(int idNumber, String name, String address, String phoneNumber, String emailAddress) { // fully argumented constructor for person
    
        try { // Start of try clause to catch potential exceptions (I'm not sure if I should have done this for every parameter, I keep getting compiler issues)
        
            if (name == null || address == null || phoneNumber == null || emailAddress == null) { //if any pointer is null
            
                throw new NullPointerException("One or more String parameters are null.");      //append new error message and throw nullpointer exception
            
            }
            
            this.idNumber = idNumber; // sets this idNumber to the input idNumber
            this.name = name; // sets this name to the input name
            this.address = address; // sets this address to the input address
            this.phoneNumber = phoneNumber; // sets this phoneNumber to the input phoneNumber
            this.emailAddress = emailAddress; // sets this emailAddress to the input emailAddress
        
        } catch (NullPointerException e) { // Catch block for NullPointerException
        
            System.err.println("Error: " + e.getMessage() + ". Initializing with default values.");
            // Initialize with default values upon exception (can't invoke this() this deep sadly)
            this.idNumber = -111111; // assign idNumber with default -111111
            this.name = "unknown"; // assign name with default unknown
            this.address = "unknown"; // assign address with default unknown
            this.phoneNumber = "unknown"; // assign phoneNumber with default unknown
            this.emailAddress = "unknown"; // assign emailAddress with default unknown
        
        }
    }
    
    public void setidNumber(int idNumber) { // setter method for idNumber
        this.idNumber = idNumber; // Assigns this.idNumber with the input idNumber 
    }
    
    public int getIdNumber() { // getter method for idNumber
        return idNumber; // returns idNumber to the caller.
    }
    
    public void setName(String name) { // setter method for name
        this.name = name; // Assigns this.name with the input name
    }
    
    public String getName() { // getter method for name
        return name; // returns name to the caller.
    }
    
    public void setAddress(String address) { // setter method for address
        this.address = address; // Assigns this.address with the input address
    }
    
    public String getAddress() { // getter method for address
        return address; // returns address to the caller.
    }
    
    public void setphoneNumber(String phoneNumber) { // setter method for phoneNumber 
        this.phoneNumber = phoneNumber; // Assigns this.phoneNumber with the input phoneNumber
    }
    
    public String getphoneNumber() { // getter method for phoneNumber
        return phoneNumber; // returns phoneNumber to the caller.
    }
    
    public void setemailAddress(String emailAddress) { // setter method for emailAddress
        this.emailAddress = emailAddress; // Assigns this.emailAddress with the input emailAddress
    }
    
    public String getemailAddress() { // getter method for emailAddress
        return emailAddress; // returns emailAddress to the caller.
    }
    
    @Override
    public String toString() { // toString method to override Object's toString method
        return "Person - " + name; // return the object type (person) along with the name
    }

} //End of Person class

class Student extends Person { // Beginning of Student subclass of person, bottom of hierarchy branch
    
    private static final int FRESHMAN = 0; // Initialize final int constant FRESHMAN to 0 to denote class status freshman
    private static final int SOPHOMORE = 1; // Initialize final int constant SOPHOMORE to 1 to denote class status sophomore
    private static final int JUNIOR = 2; // Initialize final int constant JUNIOR to 2 to denote class status junior
    private static final int SENIOR = 3; // Initialize final int constant SENIOR to 3 to denote class status senior
    private static final String[] classStatusNames = {"Freshman","Sophomore","Junior","Senior"}; // Initialize final string array to contain the names of each class status with index corresponding to constant
    
    private int classStatus; // Initialize integer reference variable classStatus to denote the Student's current progression in school
    
    public Student() { // Default constructor for Student object
        
        super(); // call superclass Person's default constructor
        this.classStatus = -1; // Assign this classStatus with default value -1
    
    }
    
    public Student(int classStatus, int idNumber, String name, String address, String phoneNumber, String emailAddress) { // Fully argumented constructor for Student object
        
        super(idNumber, name, address, phoneNumber, emailAddress); // Call superclass Person's constructor for idNumber, name, address, phoneNumber, and email
      
        try { // Start of try clause to catch potential exceptions
      
                        if (classStatus < FRESHMAN || classStatus > SENIOR) {
      
                throw new InputMismatchException("Invalid class status. Must be 0, 1, 2, or 3."); //append error message and throw InputMismatch exception
      
            }
      
            this.classStatus = classStatus; // Assign this classStatus with the input classStatus
      
        } catch (InputMismatchException e) { // Catch block for InputMismatchException
      
            System.err.println("Error: " + e.getMessage() + ". Initializing class status to -1."); //output error message from thrown exception
            this.classStatus = -1; // Set to a default invalid value -1
      
        }
    }

    public void setClassStatus(int classStatus) { // setter method for classStatus
        this.classStatus = classStatus; // Assigns this.classStatus with the input classStatus
    }
    
    public String getClassStatus() { // getter method for classStatus that returns string with the class status' actual name
        return classStatusNames[classStatus]; // returns classStatus to the caller.
    }
    
    @Override
    public String toString() { // toString method to override Object's
        return "Student - " + getName(); // return object type (Student) plus name field from Person superclass
    }

} //End of Student Class

class Employee extends Person { //Beginning of subclass employee of Person, this is a node in the hierarchy with further subclasses
    
    private int officeNumber; //Initialize reference integer officeNumber for the Employee's office number
    private double salary;    //Initialize reference double salary for the Employee's annual salary
    private MyDate dateHired; //Initialize new reference MyDate object dateHired for the date Employee was brought aboard
    
    public Employee(int officeNumber, double salary, int idNumber, String name, String address, String phoneNumber, String emailAddress) { // Fully argumented constructor for Employee object
        
        super(idNumber, name, address, phoneNumber, emailAddress); // Call superclass Person's argumented constructor for idNumber, name, address, phoneNumber, and emailAddress
        
        try { // Start of try clause to catch potential exceptions
            
            if (salary < 0) {
        
                throw new InputMismatchException("Enter a valid non-negative salary.");
        
            }
        
            this.officeNumber = officeNumber; // Assign this officeNumber with the input officeNumber.
            this.salary = salary; // Assign this salary with input slary
            this.dateHired = new MyDate(); // Assign dateHired with a newly initialized MyDate object
        
        } catch (InputMismatchException e) { // Catch block for InputMismatchException
        
            System.err.println("Error: " + e.getMessage() + ". Initializing salary to 0."); //print error message
            this.officeNumber = -1; //Assign to a default -1
            this.salary = -1.0; //Assign to a default value -1.0
            this.dateHired = new MyDate(); // assign dateHired with new MyDate object (this is presumed as a placeholder)
        
        }
    }
    
    public Employee() { // Default constructor for Employee object
   
        super(); // call the superclass Person's default constructor
        this.officeNumber = -1; // assign officeNumber with default -1 
        this.salary = -1.0; // assign salary with default -1
        this.dateHired = new MyDate(); // assign dateHired with new MyDate object (this is presumed as a placeholder)
   
    }
      
    
    public void setOfficeNumber(int officeNumber) { // setter method for officeNumber
        this.officeNumber = officeNumber; // Assigns this.officeNumber with the input officeNumber
    }
    
    public int getOfficeNumber() { // getter method for officeNumber
        return officeNumber; // returns officeNumber to the caller.
    }
    
    public void setSalary(int salary) { // setter method for salary 
        this.salary = salary; // Assigns this.salary with the input salary
    }
    
    public double getSalary() { // getter method for salary
        return salary; // returns salary to the caller.
    }
    
    public void setDateHired(MyDate dateHired) { // setter method for dateHired
        this.dateHired = dateHired; // Assigns this.dateHired with the input dateHired
    }
    
    public String getDateHired() { // getter method for dateHired
        return dateHired.getMonth() + 1 + "/" + dateHired.getDay() + "/" + dateHired.getYear(); // returns dateHired to the caller in MM/DD/YYYY format.
    }
    
    @Override
    public String toString() { // toString method for Employee class
        return "Employee - " + getName(); // return the object type as well as the assigned name
    }
    
} //end of Employee class

class Faculty extends Employee { //Beginning of Faculty subclass of Employee, bottom of hierarchy branch

    private String officeHours; //Initialize reference String officeHours to contain a string with office hours seperated by new line characters
    private String rank;        //Initialize reference String rank to contain a string with the faculty's current rank
    
    public Faculty (int officeNumber, double salary, int idNumber, String officeHours, String rank, String name, String address, String phoneNumber, String emailAddress){ // Fully argumented constructor for Faculty with try/catch clause for default values
    
        super(officeNumber, salary, idNumber, name, address, phoneNumber, emailAddress); // Call superclass argumented constructor with officeNumber, salary, idNumber, name, address, phoneNumber, emailAddress as args
       
        try { // Start of try clause to catch potential exceptions
       
            if (officeHours == null || rank == null) {
       
                throw new NullPointerException("Office hours or rank cannot be null."); //append error message and throw new nullpointer exception
       
            }
       
            this.officeHours = officeHours; // Assign this officeHours with input officeHours
            this.rank = rank; // Assign this rank with the input rank
       
        } catch (NullPointerException e) { // Catch block for NullPointerException]
       
            System.err.println("Error: " + e.getMessage() + ". Initializing with 'unknown' values."); //print full error message
            this.officeHours = "unknown"; //initialize officeHours with default value 'unknown'
            this.rank = "unknown";        //initialize rank with default value 'unknown'
       
        }
    }
    
    public Faculty() { // Default constructor for Faculty
    
        super(); // call the default constructor from the superclass
        this.officeHours = "unknown"; // assign officeHours with default unknown
        this.rank = "unkown"; // assign rank with default unknown 
    
    }
    
    public void setOfficeHours(String officeHours) { // setter method for officeHours 
        this.officeHours = officeHours; // Assigns this.officeHours with the input officeHours
    }
    
    public String getOfficeHours() { // getter method for officeHours
        return officeHours; // returns officeHours to the caller.
    }
    
    public void setRank(String rank) { // setter method for rank
        this.rank = rank; // Assigns this.rank with the input rank
    }
    
    public String getrank() { // getter method for rank
        return rank; // returns rank to the caller.
    }
    
    @Override
    public String toString() { // toString method overriding Object's
        return "Faculty - " + getName(); // return object type (Faculty) plus name field from Person superclass
    }
    
} //End of Faculty class

class Staff extends Employee { //Beginning of Staff subclass of Employee, botom of class hierarchy branch

    private String title;//Initialize reference String title for the Staff's current title
    
    public Staff (int officeNumber, double salary, int idNumber, String title, String name, String address, String phoneNumber, String emailAddress){ // fully argumented constructor for Staff
    
        super(officeNumber, salary, idNumber, name, address, phoneNumber, emailAddress); // call the superclass constructor for officeNumber, salary, idNumber, name address, phoneNumber, emailAddress
    
        try { // Start of try clause to catch nullpointers
    
            if (title == null) { //if title has is null
    
                throw new NullPointerException("Title cannot be null."); //print error message and throw exception
    
            }
    
            this.title = title; // Assign this title with the input title
    
        } catch (NullPointerException e) { // Catch block for NullPointerException
    
            System.err.println("Error: " + e.getMessage() + ". Initializing title to 'unknown'."); //print new error message for thrown exception
            this.title = "unknown"; // Set to a default value
    
        }
    }
    
    public Staff() { // Default constructor for Staff
        super(); // Call default constructor from superclass Employee
        this.title = "unknown"; // assign rank with default unknown 
    }
    
    public void setTitle(String title) { // setter method for title
        this.title = title; // Assigns this.title with the input title
    }
    
    public String getTitle() { // getter method for title
        return title; // returns title to the caller.
    }
    
    @Override
    public String toString() { // toString method overriding Object's
        return "Staff - " + getName(); // return object type (Staff) plus name field from Person superclass
    }
    
} //end of Staff class

class MyDate { //Beginning of custom MyDate class

    GregorianCalendar date;//Initialize a new reference GregorianCalendar object called date

    private int year;      //Initialize new reference integer for year
    private int month;     //Initialize new reference integer for month
    private int day;       //Initialize new reference integer for day
    
    public MyDate() {
        
        this.date = new GregorianCalendar(year, month, day); //create a new GregorianCalendar object and assign to date
        this.year = date.get(Calendar.YEAR);                 //assign year with int state Calendar.YEAR
        this.month = date.get(Calendar.MONTH);               //assign month with int state Calender.MONTH
        this.day = date.get(Calendar.DAY_OF_MONTH);          //assign day with int state Calender.DAY_OF_MONTH
    
    }
    
    public MyDate(long unixTime) {           //fully argumented constructor for a specified unix epoch time (in ms) represented long integer
        this.date = new GregorianCalendar(); //Initialize a new GregorianCalender object with no arguments and assign to date
        this.setDate(unixTime);              //set the date to the specified unix time
    }
    
    public MyDate(int year, int month, int day) {  //fully argumented constructor for a YYYY/MM/DD input
        
         try { // Start of try clause to catch potential exceptions
        
             this.date = new GregorianCalendar(year, month, day); //create a new GregorianCalendar object and assign to date
             this.year = date.get(Calendar.YEAR);                 //assign year with int state Calendar.YEAR
             this.month = date.get(Calendar.MONTH);               //assign month with int state Calender.MONTH
             this.day = date.get(Calendar.DAY_OF_MONTH);          //assign day with int state Calender.DAY_OF_MONTH
        
         } catch (IllegalArgumentException e) { // Catch for invalid date parameters
        
             System.err.println("Error: Invalid date provided. Setting to current date."); //Print error message to console
             this.date = new GregorianCalendar(); // Fallback to current date on invalid input
             this.year = date.get(Calendar.YEAR);         //assign year with int state Calendar.YEAR
             this.month = date.get(Calendar.MONTH);       //assign month with int state Calender.MONTH
             this.day = date.get(Calendar.DAY_OF_MONTH);  //assign day with int state Calender.DAY_OF_MONTH
        
         }
    }
    
    public void setDate(long unixTime) {       //setDate method that accepts a long integer unix epoch time (in ms) as an argument
    
        this.date.setTimeInMillis(unixTime);         //assign the current date GregorianCalender object with the input unix time in milliseconds
        this.year = date.get(Calendar.YEAR);         //assign year with int state Calendar.YEAR
        this.month = date.get(Calendar.MONTH);       //assign month with int state Calender.MONTH
        this.day = date.get(Calendar.DAY_OF_MONTH);  //assign day with int state Calender.DAY_OF_MONTH
    
    }
    
    public int getYear() { //getter method for year
        return this.year;  //return the integer value for year
    }
    
    public int getMonth() {//getter method for month
        return this.month + 1; //return this month + 1 because GregorianCalendar uses 0 for DAY_OF_MONTH (and I could see this being beneficial to keep that way for arrays)
    }
    
    public int getDay() {  //getter method for Day
        return this.day;   //return the current day of the month
    }
    
} //end of MyDate

public class Chap11PP_Christopher {   //This is the public level class for containing the test program

    public static void main(String[] args){ //Beginning of Main method for test program
        
        ArrayList<Person> printTestList = new ArrayList<>(); //initialize a new array list to hold the top most superclass Person
        
        printTestList.add(new Person(399999, "Samantha Samsworth", "1233 Some Street, Sometown", "830-555-5555", "samsworth@school.edu"));                                   //Make a new Person John Johnson
        printTestList.add(new Employee(304, 56000, 400000, "Stan Stanmanson", "1234 Some Street, Sometown", "719-555-5555", "Stanmanson@school.edu"));               //Make a new Employee Stan Stanmanson
        printTestList.add(new Student(2, 400001, "Alice Allison", "3244 Another Street, Sometown", "719-555-5554", "allison@school.edu"));                           //Make a new Student Alice Allison
        printTestList.add(new Faculty(506, 40000, 400002, "Mon-Wed: 11:00AM-2:00PM\nThurs: None\nFri: 12:00PM-1:00PM", "Head of Biology Dept", "Billy-Bob Williams", "2323 Another Street, Sometown", "719-554-5554", "williams2@school.edu")); //Make a new Faculty Billy-Bob Williams
        printTestList.add(new Staff(204, 30000, 199993, "Head of Maitainence", "Will Williams", "2123 Some Street, Sometown", "719-444-4444", "williams@school.edu"));  //make a new Staff Will Williams
        
        for(int i = 0; i < printTestList.size(); i++) {  //For index i = 0 until it reachest printTestList.size() - 1
            System.out.println(printTestList.get(i));    //print the object found at that index invoking its toString() method for each object
        }
        
        Employee testEmployee = (Employee) printTestList.get(1); //Assign the employee from the list to a new reference variable by explicitly casting as Employee
        Student testStudent = (Student) printTestList.get(2);    //Assign the student from the list to a new reference variable by explicitly casting as Student
        Faculty testFaculty = (Faculty) printTestList.get(3);    //Assign the faculty from the list to a new reference variable by explicitly casting as faculty
        
        System.out.println();
        System.out.println(testEmployee + " was hired on: " + testEmployee.getDateHired() + "\n");                                      //Testing custom MyDate object
        System.out.println(printTestList.get(2) + " is a " + testStudent.getClassStatus() +"\n");                                //Testing classStatus array
        System.out.println(printTestList.get(3) + "\nhas office hours at the following times:\n" + testFaculty.getOfficeHours());//Testing officeHours for fun
    
    } //End main test program
} //End public facing class