//Program:  Midterm Project - Shopping Interface
//Program Description:  This is a test program for a number of classes representing an online storefront. There is a inventory class hierarchy for managing
//the inventory on the store's side and the customer's cart through their respective concrete subclasses. A customer class with a unique name, address, and 
//order history and the ability to pla
ce orders using electronic payments. A class hierarchy for products beginning with the topmost abtract Product class
//while making use of the PhysicalProduct and DigitalProduct interfaces. A class hierarchy for payments beginning with an abstract Payment class and allowing
//for Credit/Debit/Paypal/Echeck payments and properly masking the input information. The test program populates a store front and allows the user to access
//the store, add/remove items to/from their carts, place orders and input payment info, view their order history, or exit the program altogether.
//Inputs: The keyboard is the primary input for this program, although system time is used to generate fake digital product codes.
//Outputs:  The primary output is the java console, but realistically this could be reworked to print to anything (files, etc.)

import java.util.ArrayList; //Import the ArrayList class for dynamic list storage
import java.util.Scanner; //Import the Scanner class for receiving user input
import java.util.InputMismatchException; //Import InputMismatchException for catching incorrect menu inputs
import java.util.Date; //Import Date for generating fake activation codes for digital products
import java.util.Random; //Import Random for generating fake activation codes for digital products

public class MidtermPP_Christopher {      //Beginning of public facing MidtermPP_Christopher class containing the test program

   public static void main(String[] args) { //Beginning of the static main method
      
      Scanner keyboardInput = new Scanner(System.in); //Initialize a scanner object for reading user input
      
      Customer newCustomer = newUser(keyboardInput); //Call newUser method to create and return a new Customer object via user prompt
      Inventory storeInventory = initializeInventory(); //Call initializeInventory method to create and return the store's initial stock
      ShoppingCart currentCart = new ShoppingCart();    //Initialize the customer's ShoppingCart object to be empty

      menuPrompt(newCustomer, currentCart, storeInventory, keyboardInput); //Start the main menu loop for user interaction
      
   }
   
   public static Inventory initializeInventory() { //Static method to set up the store's stock at the start of the program
      
      StoreInventory storeInventory = new StoreInventory(); //Create a new StoreInventory object to hold the store's stock
      
      Product tv = new Electronics("30\" Color CRT TV", 299.99, 5, "Sony", "Trinitron", new String[]{"Aisle 1", "Shelf 3"});          //Create a new Electronics product (TV) instance
      Product laptop = new Electronics("Commodore Amiga", 1299.99, 2, "Commodore", "Amiga 1200", new String[]{"Aisle 1", "Shelf 1"});  //Create a new Electronics product (Laptop) instance
      Product novel = new Book("The War of the Worlds", 9.99, 20, "H.G. Wells", "978-0804139021", new String[]{"Aisle 5", "Bin B"});   //Create a new Book product (Novel) instance
      Product eNovel = new EBook("The War of the Worlds (.TXT)", 4.99, 20, "H.G. Wells", "978-0804139021");                          //Create a new EBook product (eNovel) instance of the above novel
      Product textbook = new Book("Data Structures", 75.50, 10, "D. Liang", "978-1234567890", new String[]{"Aisle 5", "Bin A"});    //Create a new Book product (Textbook) instance
      Product eTextbook = new EBook("Data Structures (.TXT)", 32.75, 10, "D. Liang", "978-1234567890");                              //Create a new EBook product (eTextbook) instance of the above textbook
      
      storeInventory.addItem(tv);         //Add the TV object to the store's inventory list
      storeInventory.addItem(laptop);     //Add the Laptop object to the store's inventory list
      storeInventory.addItem(novel);      //Add the Novel object to the store's inventory list
      storeInventory.addItem(eNovel);     //Add the eNovel object to the store's inventory list
      storeInventory.addItem(textbook);   //Add the Textbook object to the store's inventory list
      storeInventory.addItem(eTextbook);  //Add the eTextbook object to the store's inventory list
      
      return storeInventory; //Return the fully populated StoreInventory object (polymorphically as Inventory)
   }
   
   public static Customer newUser(Scanner keyboardInput) { //Static method to get initial user details and create a Customer
      
      String name;    //Declare a String reference to hold the customer's name
      String address; //Declare a String reference to hold the customer's address
      
      System.out.println("Welcome to CompuServ's Electronic Department Store!"); //Print a welcome message to the console
      System.out.println("Please enter your full legal name and press enter"); //Prompt the user for their full name
      
      name = keyboardInput.nextLine(); //Read the full line of input for the name
      
      System.out.println("Please enter your shipping address and press enter"); //Prompt the user for their shipping address
      
      address = keyboardInput.nextLine(); //Read the full line of input for the address
      
      return new Customer(name, address); //Create and return a new Customer object with the collected name and address
      
   }
   
   public static void menuPrompt(Customer newCustomer, ShoppingCart cart, Inventory storeInventory, Scanner keyboardInput) { //Method to manage the main menu interface
      
      boolean isExit = false; //Initialize the exit flag to false to ensure the loop starts
      int choice = 0;         //Initialize the choice variable to hold the user's menu selection
      
      while (isExit == false) { //Start the main program loop, continuing until isExit is true
         System.out.println("\n--- Main Menu for " + newCustomer.getName() + " ---"); //Print the main menu header with the customer's name
         System.out.println("(1) View Store Inventory"); //Display menu option 1: View Inventory
         System.out.println("(2) View Shopping Cart"); //Display menu option 2: View Cart
         System.out.println("(3) Add Product to Cart"); //Display menu option 3: Add to Cart
         System.out.println("(4) Remove Product from Cart"); //Display menu option 4: Remove from Cart
         System.out.println("(5) Checkout (Place Order)"); //Display menu option 5: Checkout
         System.out.println("(6) View Order History"); //Display menu option 6: View History
         System.out.println("(7) Exit Store"); //Display menu option 7: Exit Program
         System.out.print("Please enter your choice (1-7): "); //Prompt the user for input
         
         if (keyboardInput.hasNextInt()) { //If the next available token is an integer value
            choice = keyboardInput.nextInt(); //Read the integer input for the menu choice
            keyboardInput.nextLine(); //Consume the leftover newline character from the input
         } else {                      //Otherwise
            keyboardInput.nextLine(); //Consume the invalid input (non-integer string)
            choice = 0; //Set choice to 0 to force the default error case
         }
         
         //Switch statement to handle menu options
         switch (choice) { //Begin switch block based on the user's choice
            case 1:  //if choice is 1
               storeInventory.display(); //Call the Inventory object's display method to show stock
               break;   //break from switch structure
            case 2:  //if choice is 2
               cart.display(); //Call the ShoppingCart object's display method to show contents
               break;   //break from switch structure
            case 3:  //if choice is 3
               addProductToCart(cart, storeInventory, keyboardInput); //Call the addProductToCart method to perform the operation
               break;   //break from switch structure
            case 4:  //if choice is 4
               removeProductFromCart(cart, storeInventory, keyboardInput); //Call the removeProductFromCart method to perform the operation
               break;   //break from switch structure
            case 5:  //if choice is 5
               newCustomer.placeOrder(cart, keyboardInput); //Call the Customer object's placeOrder method to finalize transaction
               //Clear the cart after a successful order
               cart.getInv().clear(); //Clear the underlying ArrayList inside the ShoppingCart object
               break;   //break from switch structure
            case 6:  //if choice is 6
               newCustomer.printOrderHistory(newCustomer.getAddress()); //Call the Customer object's printOrderHistory method
               break;   //break from switch structure
            case 7:  //if choice is 7
               isExit = true; //Set the exit flag to true to terminate the while loop
               System.out.println("Thank you for shopping with us! Goodbye."); //Print a final goodbye message
               break;   //break from switch structure
            default: //default option if choice is none of the previous options
               System.out.println("Invalid choice. Please enter a number between 1 and 7."); //Output error if the choice was outside the valid range
         }
      }
   }
   
   public static void addProductToCart(ShoppingCart cart, Inventory storeInventory, Scanner keyboardInput) { //Method to add a product from the store to the cart
      storeInventory.display(); //Show the available stock by calling the display method
      if (storeInventory.getInv().isEmpty()) return; //If the store inventory list is empty, if so, exit the method
      
      System.out.print("Enter the number of the product to add to your cart: "); //Prompt the user to select an item number
      //Read the user's choice (subtract 1 for 0-based array index)
      int itemIndex = keyboardInput.nextInt() - 1; //Read the user's input and subtract 1 for the 0-based index
      keyboardInput.nextLine(); //Consume newline leftover in the buffer
      
      //If the input index is within the valid range
      if (itemIndex >= 0 && itemIndex < storeInventory.getInv().size()) { //If the calculated index is a valid list index
         Product selectedItem = storeInventory.getInv().get(itemIndex); //Get the Product object from the store inventory using the valid index
         
         //Only add if there is stock available
         if (selectedItem.getQuantity() > 0) { //If the quantity in stock for the selected item is greater than 0
            
             //Create a *new* object for the cart to ensure its quantity is tracked separately.
             Product cartItem = null; //Initialize a new Product reference for the cart item
             if (selectedItem instanceof Electronics) { //If the selected item is an Electronics object
                Electronics e = (Electronics) selectedItem; //Cast the selected item to its concrete Electronics type
                cartItem = new Electronics(e.getName(), e.getPrice(), 1, e.getManufacturer(), e.getModel(), e.getShelfLocation()); //Create a new Electronics object with quantity 1 for the cart
             } 
             else if (selectedItem instanceof Book) { //If the selected item is a Book object
                Book b = (Book) selectedItem; //Cast the selected item to its concrete Book type
                cartItem = new Book(b.getName(), b.getPrice(), 1, b.getAuthor(), b.getIsbn(), b.getShelfLocation()); //Create a new Book object with quantity 1 for the cart
             }
             else if (selectedItem instanceof EBook) { //If the selected item is a Book object
                EBook e = (EBook) selectedItem; //Cast the selected item to its concrete Book type
                cartItem = new EBook(e.getName(), e.getPrice(), 1, e.getAuthor(), e.getIsbn()); //Create a new Book object with quantity 1 for the cart
             }
             
             //Add the new item to the cart and decrement the stock
             if (cartItem != null) { //If the cart item was successfully instantiated
                 cart.addItem(cartItem);       //Add the newly created item to the customer's cart list
                 selectedItem.decrement(1);    //Decrement the quantity of the item in the store's stock by 1
                 System.out.println(selectedItem.getName() + " added to cart."); //Confirm the item was successfully added
             }
             
         } else {                                                                                    //Otherwise
             System.out.println("Sorry, " + selectedItem.getName() + " is currently out of stock."); //Output error if out of stock
         }
      } else {                                          //Otherwise
         System.out.println("Invalid product number."); //Output error if the index was invalid
      }
   }
   
   public static void removeProductFromCart(ShoppingCart cart, Inventory storeInventory, Scanner keyboardInput) { //Method to remove a product from the cart
      cart.display(); //Show the current cart contents to the user
      if (cart.getInv().isEmpty()) return; //If the cart is empty, if so, exit the method
      
      System.out.print("Enter the number of the product to remove from your cart: "); //Prompt the user to select an item number
      
      int itemIndex = keyboardInput.nextInt() - 1; //Read the user's input and subtract 1 for the 0-based index
      keyboardInput.nextLine(); //Consume newline leftover in the buffer
      
      if (itemIndex >= 0 && itemIndex < cart.getInv().size()) { //If the calculated index is a valid list index
         Product removedItem = cart.getInv().get(itemIndex); //Get the specific Product object to be removed from the cart
         
         
         for (Product stockItem : storeInventory.getInv()) { //Loop through the store's inventory items
          
             if (stockItem.getName().equals(removedItem.getName())) { //If the name of the stock item matches the removed item's name
                 stockItem.increment(removedItem.getQuantity()); //Return the entire quantity of the cart line item back to the store stock
                 break; //Exit the for loop once the stock item is found and updated
             }
         }
        
         cart.removeItem(removedItem); //Remove the specific Product object from the cart list
         System.out.println(removedItem.getName() + " removed from cart."); //Confirm the item was successfully removed
         
      } else {                                          //Otherwise
         System.out.println("Invalid product number."); //Output error if the index was invalid
      }
   }

}

class Customer {     //Beginning of Customer Class

   private String name;                   //Create new reference string name to hold Customer's name
   private String address;                //Create new reference string address to hold Customer's address
   private ArrayList<String> orderHistory; //Create a new reference ArrayList to hold Order objects
   
   public Customer() {     //Default constructor for customer, hypothetically for a guest account
   
      this.name = "GUEST";                         //Assign this customer's name with the string literal "GUEST"
      this.address = "N/A";                        //Assign this customer's address with the string literal "N/A"
      this.orderHistory = new ArrayList<String>();  //Initialize the orderHistory with a new empty ArrayList for Order objects
   
   }
   
   public Customer(String name, String address) {  //Argumented constructor for Customer with input name and address
   
      this.name = name;                            //Assign this customer's name with the input name
      this.address = address;                      //Assign this customer's address with the input address
      this.orderHistory = new ArrayList<String>();  //Initialize the orderHistory with a new empty ArrayList for Order objects
   
   }
   
   public String getName() {  //Getter method for name
      return this.name;       //return the customer's name String
   }
   
   public String getAddress() {  //Getter method for address
      return this.address;       //return this customer's address as string
   }
   
   public Order placeOrder(ShoppingCart cart, Scanner keyboardInput) { //Method to convert cart to order
      if (cart.getInv().isEmpty()) { //If the underlying inventory list in the cart is empty
         System.out.println("Cannot place an order, your cart is empty."); //Output error message if cart is empty
         return null; //Return null if no order can be placed
      }
      
      System.out.println("\n--- Proceeding to Checkout ---\n"); //Display checkout header
      cart.display(); //Show the cart contents and final costs before payment
      double amount = cart.calculateFinalCost(); //Calculate and store the final cost including tax
      
      Order newOrder = new Order(cart, amount, keyboardInput); //Create a new Order object, which internally calls paymentPrompt
      
      this.orderHistory.add(newOrder.generateOrderSummary(address)); //Add the new Order object to the order history ArrayList
      
      System.out.println(newOrder.generateOrderSummary(address)); //Print the full summary of the placed order
      System.out.println("Order placed successfully! Thank you, " + this.name + "."); //Confirmation message
      return newOrder; //Return the newly created Order object
   }
   
   public void printOrderHistory(String address) { //Method to display the customer's past orders
      System.out.println("\n--- Order History for " + this.name + " ---"); //Print the history header
      if (this.orderHistory.isEmpty()) { //If the order history is empty
         System.out.println("No past orders found."); //Output message if no orders exist
         return; //return control to caller
      }
      
      for (int i = 0; i < this.orderHistory.size(); i++) { //Start loop from index 0 to the size of the history list
         System.out.println("--- Order #" + (i + 1) + " ---"); //Print a separator for each order with its number (i+1)
         System.out.println(this.orderHistory.get(i)); //Get the Order object at index 'i' and print its summary string
      }
      System.out.println("---------------------------------"); //Print a final separator line
   }
   
   public String toString() { //Override the default toString method
      return "Name: " + this.name + "\nAddress: " + this.address; //Return a formatted string with name and address
   }
}

class Order { //Beginning of Order Class

   private ShoppingCart newOrder; //Reference to the shopping cart items for this order
   private Payment payment;       //Reference to the Payment object used for this order
   
   public Order(ShoppingCart newOrder, double amount, Scanner keyboardInput) { //Argumented constructor for Order
  
      this.newOrder = newOrder;                            //Store the ShoppingCart object reference
      this.payment = paymentPrompt(amount, keyboardInput); //Call paymentPrompt to handle payment and store the resulting Payment object
  
   }
   
   
   public Payment paymentPrompt(double amount, Scanner keyboardInput) { //Beginning of the payment prompt method
      
      Payment chosenPayment = null;  //Initialize reference variable for the user's desired payment method
      boolean isValidChoice = false; //Initializing isValidChoice as false for the main error checking loop
      int inputNumber = 0;           //Initializing inputNumber to 0
      
      do {        //Main loop should execute once if the first input is valid, will continue to execute until the input is valid
      
         System.out.println("\n--- Payment Options ---"); //Display the payment header
         System.out.println("Order Total: $" + String.format("%.2f", amount)); //Display the total amount due formatted to two decimal places
         System.out.println("Please select a payment option choice by typing\n the corresponding number and hitting enter:"); //Instruction prompt for the user
         System.out.println("(1) Credit/Debit Card"); //Display option 1: Credit/Debit Card
         System.out.println("(2) Paypal");            //Display option 2: Paypal
         System.out.println("(3) E-Check");           //Display option 3: E-Check
      
         try {                                                    //Try catch block for out-of-range integers and non-integer inputs
            inputNumber = keyboardInput.nextInt();                //Try to get the next integer from the scanner for the choice
            if (inputNumber < 1 || inputNumber > 3) {             //If the integer value is outside the range 1-3 (using logical OR)
               System.out.println("Please enter a valid option from 1 to 3 listed below:");  //Output error message to user
               isValidChoice = false;                                                        //set isValidChoice to false so the loop continues
            }
            else {                                                //Otherwise if the value is 1, 2, or 3
               isValidChoice = true;                              //The choice is valid and the loop can end
               
               switch(inputNumber) { //Begin switch block to handle the valid choice
                  case 1: //Case for Credit/Debit Card
                     chosenPayment = cardPrompt(amount, keyboardInput); //Call the cardPrompt method to get details
                     break; //break from switch structure
                  case 2: //Case for Paypal
                     chosenPayment = paypalPrompt(amount, keyboardInput); //Call the paypalPrompt method to get details
                     break; //break from switch structure
                  case 3: //Case for E-Check
                     chosenPayment = eCheckPrompt(amount, keyboardInput); //Call the eCheckPrompt method to get details
                     break; //break from switch structure
               }
            }
         }         
         catch (InputMismatchException e1) { //Catch non-integer input (InputMismatchException)
            System.out.println("Error, please enter an integer from the options below:"); //Output error message
            keyboardInput.nextLine();  //Consume whatever was in the scanner to cause the exception to clear buffer
            isValidChoice = false;     //set isValidChoice to false to the loop continues
         }
         
      } while (isValidChoice == false);  //continue the loop if the choice is invalid in either way
      
      return chosenPayment;  //return the final concrete Payment object
      
   }

   public CreditDebit cardPrompt(double amount, Scanner keyboardInput) { //Method for collecting Credit/Debit card details
   
      boolean isValidInput = false; //Initialize flag for input validation loop
      String cardNumber = ""; //Initialize string for card number
      String cardExpiration = ""; //Initialize string for card expiration
      int cvv = 0; //Initialize integer for CVV
      
      keyboardInput.nextLine(); //Consume the leftover newline from nextInt() in paymentPrompt

      while(!isValidInput) { //Start validation loop for card number
         System.out.println("Please enter your 16-digit credit/debit card number:"); //Prompt for card number
         cardNumber = keyboardInput.nextLine(); //Read card number
         
         if(cardNumber.length() != 16){ //If the length is exactly 16 digits
            System.out.println("Error: Card number must be 16 digits long. Try again."); //Output length error
            continue; //Skip the rest of the loop and re-prompt
         }
         
         boolean allDigits = true; //Initialize flag to assume all characters are digits
         //If all characters are digits
         for(int stringIndex = 0; stringIndex < cardNumber.length(); stringIndex++) { //Loop through each character
            if(!Character.isDigit(cardNumber.charAt(stringIndex))) { //If the character is NOT a digit
               System.out.println("Error: Card number cannot contain characters other than digits (0-9). Try again."); //Output character type error
               allDigits = false; //Set flag to false
               break; //Exit the for loop
            }
         }
         if (allDigits) { //If the flag remains true (all characters were digits)
            isValidInput = true; //Card number is valid, exit the while loop
         }
      }
      
      isValidInput = false; //Reset the validation flag for the next input
      
      while(!isValidInput) { //Start validation loop for expiration date
         System.out.println("Please enter the expiration date (MM/YY):"); //Prompt for expiration date
         cardExpiration = keyboardInput.nextLine(); //Read expiration date
         
         if(cardExpiration.length() != 5 || cardExpiration.charAt(2) != '/') { //Check length and format
            System.out.println("Error: Please use the format MM/YY. Try again."); //Output format error
         } else {                //Otherwise
            isValidInput = true; //Input is valid, exit the while loop
         }
      }
      
      isValidInput = false; //Reset the validation flag for the next input

      while(!isValidInput) { //Start validation loop for CVV
         System.out.println("Please enter the 3-digit CVV:"); //Prompt for CVV
         
         try { //Try block to catch non-numeric input
             String cvvString = keyboardInput.nextLine(); //Read CVV string
             if (cvvString.length() != 3) { //If the length is exactly 3
                 System.out.println("Error: CVV must be 3 digits long. Try again."); //Output length error
                 continue; //Skip the rest of the try block and re-prompt
             }
             cvv = Integer.parseInt(cvvString); //Convert the valid length string to an integer
             isValidInput = true; //Input is valid, exit the while loop
         } catch (NumberFormatException e) { //Catch non-integer input (NumberFormatException)
             System.out.println("Error: CVV must be a number. Try again."); //Output number format error
         }
      }

      return new CreditDebit(amount, cardNumber, cardExpiration, cvv); //Create and return the CreditDebit object
   }
   
   public Paypal paypalPrompt(double amount, Scanner keyboardInput) { //Method for collecting Paypal details
      
      keyboardInput.nextLine(); //Consume the leftover newline from nextInt() in paymentPrompt
      
      String email = ""; //Initialize string for email
      boolean isValidInput = false; //Initialize flag for input validation loop
      
      while(!isValidInput) { //Start validation loop for email
         System.out.println("Please enter your Paypal account email address:"); //Prompt for email
         email = keyboardInput.nextLine(); //Read email
         
         if (!email.contains("@") || !email.contains(".") || email.length() < 5) { //Basic sanity check for an email format (must contain "@", ".", and be long enough)
            System.out.println("Error: Please enter a valid email address. Try again."); //Output email format error
         } else {                //Otherwise
            isValidInput = true; //Input is valid, exit the while loop
         }
      }
      
      return new Paypal(amount, email); //Create and return the Paypal object
   }

   public ECheck eCheckPrompt(double amount, Scanner keyboardInput) { //Method for collecting E-Check details
   
      keyboardInput.nextLine(); //Consume the leftover newline from nextInt() in paymentPrompt
      
      String routingNumber = "";     //Initialize string for routing number
      String accountNumber = "";     //Initialize string for account number
      boolean isValidInput = false;  //Initialize flag for input validation loop
      
      //Routing Number Input (simple 9-digit length check)
      while(!isValidInput) { //Start validation loop for routing number
         System.out.println("Please enter your 9-digit bank routing number:"); //Prompt for routing number
         routingNumber = keyboardInput.nextLine(); //Read routing number
         
         if (routingNumber.length() != 9) { //If the length is exactly 9 digits
            System.out.println("Error: Routing number must be 9 digits. Try again."); //Output length error
         } else {                //Otherwise
            isValidInput = true; //Input is valid, exit the while loop
         }
      }
      
      isValidInput = false; //Reset the validation flag for the next input
      
      while(!isValidInput) { //Start validation loop for account number
         System.out.println("Please enter your bank account number:"); //Prompt for account number
         accountNumber = keyboardInput.nextLine();                     //Read account number
         
         if (accountNumber.trim().isEmpty()) {                                         //If the input is empty or just whitespace
            System.out.println("Error: Account number cannot be empty. Try again.");   //Output empty error
         } else {                                                                      //Otherwise
            isValidInput = true;                                                       //Input is valid, exit the while loop
         }
      }
      
      return new ECheck(amount, routingNumber, accountNumber); //Create and return the ECheck object
   }
   
   public double calculateTotalOrderCost() { //Method to calculate the order's final cost

      return this.newOrder.calculateFinalCost(); //Call the final cost method on the stored cart object
   }
   
   public String generateOrderSummary(String address) { //Method to build and return a formatted summary string
     
      StringBuilder summary = new StringBuilder(); //Initialize a StringBuilder for efficient string concatenation
      
      summary.append("\n==================================\n");               //Append the top border for the summary
      summary.append("        ORDER SUMMARY\n");                              //Append the summary title
      summary.append("==================================\n");                 //Append the title separator
      summary.append("Shipping Address: ").append(address).append("\n"); //Append a placeholder for the shipping address (currently uses cost)
      summary.append("Items Purchased:\n");                                   //Append the line item header
      
      double subtotal = 0.0; //Initialize subtotal variable
      
      for (Product item : this.newOrder.getInv()) { //For-each loop to iterate over the cart items
  
          double itemSalePrice = item.calculateSalePrice(0.10);   //Calculate the line item price with a 10% discount
          subtotal += itemSalePrice;                              //Add the discounted price to the running subtotal
          summary.append(String.format("- %s (Qty: %d) @ $%.2f\n---- Item Total: $%.2f\n", item.getName(), item.getQuantity(), item.getPrice(), itemSalePrice)); //Append the formatted line item detail
         
          if(item instanceof EBook) {                                                           //If the item is an instance of a DigitalProduct
             DigitalProduct digitalProduct = (DigitalProduct)item;                              //Create a new DigitalProduct reference variable and downcast item to DigitalProduct
             summary.append("---- Activation Code: " + digitalProduct.getActivation() + "\n");  //Call the particular instace of DigitalProduct's concrete implementation of getActivation() and append it to the summary StringBuilder
          }
      }

      double tax = this.newOrder.calculateTax();               //Calculate the tax amount
      double finalTotal = this.newOrder.calculateFinalCost();  //Calculate the final total amount
      
      summary.append("\nSubtotal (with discounts): ").append(String.format("$%.2f\n", subtotal));  //Append the calculated subtotal formatted to two decimal places
      summary.append("Tax:                       ").append(String.format("$%.2f\n", tax));         //Append the calculated tax formatted to two decimal places
      summary.append("----------------------------------\n");                                      //Append the separator line
      summary.append("Final Total:               ").append(String.format("$%.2f\n", finalTotal));  //Append the final total cost formatted to two decimal places
      summary.append("Payment Method:\n").append(this.payment.toString()).append("\n");            //Append the payment method details using polymorphism
      summary.append("==================================\n");                                      //Append the bottom border
      return summary.toString();                                                                   //Return the complete, formatted summary string
   }
   
}

abstract class Inventory { //Beginning of top level abstract class for Inventories
                           //This class holds the list of products for either the store or the customer's cart.

   protected ArrayList<Product> inv; //Initialize protected reference product ArrayList inv to hold all Product objects
   
   public Inventory() {                //Default constructor for initializing an empty inventory
      this.inv = new ArrayList<Product>();  //Assign reference inv with a new Arraylist of Product Objects
   }
   
   public Inventory(Product firstItem) {  //Constructor with the first Product object
      this.inv = new ArrayList<Product>();  //Assign reference inv with a new Arraylist of Product Objects
      this.inv.add(firstItem);              //Add the first input Product object to the array list
   }
   
   public void addItem(Product product) { //addItem method to add items to the ArrayList
      this.inv.add(product);              //Add the input product to the inventory list
   }
   
   public void removeItem(Product product) { //removeItem method to entirely remove a type of object from the list
      this.inv.remove(product);              //remove the specified Product object from the list
   }
   
   public ArrayList<Product> getInv() { //Getter method to access the protected product list (for external use like Order summary)
      return this.inv; //Return the underlying ArrayList of products
   }
   
   abstract public void display(); //This method is left abstract because the inventory management side and customer side would want different formats

}

class ShoppingCart extends Inventory { //ShoppingCart inherits product management from Inventory

   protected final double TAX_RATE = 0.08; //Constant for 8% sales tax (Tax calculations)
   
   public ShoppingCart() { //Default constructor calls parent default constructor
      super(); //call the default constructor of the abstract Inventory class
   }
   
   public ShoppingCart(Product firstItem) { //Argumented constructor calls parent argumented constructor
      super(firstItem); //call the argumented constructor of the abstract Inventory class
   }
   
   public double calculateTotalCost(int index) { //Recursive method to calculate the total cost
      //Base case: Reached the end of the list
      if (index >= this.inv.size()) { //If the index is out of bounds (base case for recursion)
         return 0.0; //Return 0.0 to stop the recursion
      }
      
      Product currentItem = this.inv.get(index); //Get the Product object at the current index
      //Apply a 10% universal sale to the item's cost (Discount calculations)
      double itemCost = currentItem.calculateSalePrice(0.10); //Calculate the discounted price of the current item
      
      //The recursive step: add the current item's cost to the cost of the rest of the cart
      return itemCost + calculateTotalCost(index + 1); //Add current cost to the recursive call for the next index
   }
   
   public double calculateTotalCost() { //Public non-recursive method to start the calculation
      return calculateTotalCost(0); //Start the recursive calculation from the first element (index 0)
   }
   
   public double calculateTax() { //Method to calculate the sales tax
      return calculateTotalCost() * TAX_RATE; //Multiply the pre-tax total cost by the tax rate constant
   }
   
   public double calculateFinalCost() { //Method to calculate the absolute final cost
      return calculateTotalCost() + calculateTax(); //Add the pre-tax total cost and the calculated tax amount
   }
   
   public void display() { //Implementation of the abstract display method for the cart
      System.out.println("--- Your Shopping Cart ---"); //Print the cart header
      if (this.inv.isEmpty()) { //If the cart is empty
         System.out.println("Your cart is empty."); //Output the empty message
         return; //return control to caller
      }
      double subtotal = 0.0; //Initialize a variable for the running subtotal
      //Loop through all line items in the shopping cart
      for (int i = 0; i < this.inv.size(); i++) { //Loop through the inventory list using a standard for loop
         Product item = this.inv.get(i); //Get the current Product object at index 'i'
         double itemSalePrice = item.calculateSalePrice(0.10); //Calculate the price of the line item with a 10% discount
         subtotal += itemSalePrice; //Add the discounted price to the running subtotal
         //Display item details and calculated line total
         System.out.printf("%d. %s - Total Price: $%.2f (Quantity: %d)\n", (i+1), item.getName(), itemSalePrice, item.getQuantity()); //Print the item details formatted
      }
      System.out.printf("\nSubtotal (with discounts): $%.2f\n", subtotal); //Print the calculated subtotal formatted
      System.out.printf("Tax (%.0f%%): $%.2f\n", (TAX_RATE * 100), calculateTax()); //Print the tax rate and the calculated tax amount formatted
      System.out.printf("FINAL TOTAL: $%.2f\n", calculateFinalCost()); //Print the final total cost formatted
      System.out.println("--------------------------"); //Print the footer separator
   }

}

class StoreInventory extends Inventory { //StoreInventory inherits from Inventory (mostly for the specific display() method and to make it concrete)
   //This class is used to model the store's inventory to user
   
   public void display() { //display method for the Store Inventory view
      System.out.println("--- Items available ---"); //Print the inventory header
      if (this.inv.isEmpty()) { //If the inventory list is empty
         System.out.println("Your store is empty. Oh no."); //Output the empty message for store (oh no)
         return; //return control to caller
      }
      //Loop through all line items in the inventory
      for (int i = 0; i < this.inv.size(); i++) { //Loop through the inventory list using a standard for loop
         Product item = this.inv.get(i); //Get the current Product object at index 'i'
         //Display item details including its index (i+1), name, and unit price
         System.out.printf("%d. %s - Price: $%.2f \n", (i+1), item.getName(), item.getPrice()); //Print the item details formatted
      }

   }

}

abstract class Product {         //Beginning of the top level abstract Product class in class hierarchy

   private String name;          //Initialize private reference String variable name for the item name 
   private double price;         //Initialize private reference double variable price for the item price 
   private int quantity;         //Initialize private reference integer variable quantity for item quantity 
                                 //This is used to track quantity in both inventory and cart line items.
   
   public Product() {           //Default constructor for product 
   
      this.name = "PLACEHOLDER"; //Assign name with string literal "PLACEHOLDER"
      this.price = -1.0;         //Assign price with -1.0 (invalid value)
      this.quantity = -1;        //Assign quantity with -1 (invalid value)
   
   }
   
   public Product(String name, double price, int quantity) {   //Fully argumented constructor for Product
   
      this.name = name;       //Assign this.name with the input name
      this.price = price;     //Assign this.price with the input price
      this.quantity = quantity;  //Assign this.quantity with the input quantity
      
   }
   
   public void setName(String name) {  //Setter method for item name
      this.name = name;                //assign this.name with the updated name
   }
   
   public void setPrice(double price) {   //Setter method for price
      this.price = price;                 //assign this.price with the updated price
   }
   
   public void setQuantity(int quantity) {   //Setter method for quantity
      this.quantity = quantity;              //assign this.quantity with the updated quantity
   }
   
   public String getName() {           //Getter method for item name
      return this.name;                //return this item's name as String
   }
   
   public double getPrice() {          //Getter method for price
      return this.price;               //return this item's price as double
   }
   
   public int getQuantity() {       //Getter method for quantity
      return this.quantity;         //return this item's quantity as integer
   }
   
   public void increment(int inc) {     //increment method for quantity management
      this.quantity += inc;             //increments quantity by the input value 'inc'
   }
   
   public void decrement(int dec) {     //decrement method for quantity management
      this.quantity -= dec;             //decrements quantity by the input value 'dec'
   }

   public double calculateTotalPrice() { //Method to calculate the total price of the line item
      return this.price * this.quantity; //Simply multiply price by quantity for the subtotal
   }
   
   abstract public double calculateSalePrice(double salePercent);      //Abstract sale price method
   abstract public double calculateBundlePrice(int bundleSize);       //Abstract bundle price method
}


interface PhysicalProduct {            //Interface for physical products

   public String[] getShelfLocation();                      //Must have a method signature to get the physical location array
   public void setShelfLocation(String[] newLocation);      //Must have a method signature for changing shelf locations array

}

interface DigitalProduct {          //Interface for digital products

   public String getActivation();   //Must have a method signature implemented for generating/returning an activation code

}

class Electronics extends Product implements PhysicalProduct { //Concrete subclass inherits from Product and implements PhysicalProduct

   private String manufacturer;     //Assign private reference variable for electronics' manufacturer
   private String model;            //Assign private reference variable for electronics' model
   private String[] shelfLocation;  //Assign private reference variable for physical location in store (from interface)

   public Electronics(String name, double price, int quantity, String manufacturer, String model, String[] shelfLocation) { //Argumented constructor for Electronics
     
      super(name, price, quantity);       //Call parent constructor with basic product info
      this.manufacturer = manufacturer;   //Assign the input manufacturer to the instance variable
      this.model = model;                 //Assign the input model to the instance variable
      this.shelfLocation = shelfLocation; //Assign the input shelf location array to the instance variable
  
   }
   
   public String getManufacturer() { return this.manufacturer; }  //Getter method to return the manufacturer string
   public String getModel() { return this.model; }                //Getter method to return the model string

   public double calculateSalePrice(double salePercent) { //Implementation of sale price calculation
                                                          
      return calculateTotalPrice() * (1.0 - salePercent); //Calculate total price after percentage discount
   }

   public double calculateBundlePrice(int bundleSize) { //Implementation of bundle price calculation
 
      if (getQuantity() >= bundleSize) {      //If the quantity meets or exceeds the bundle size
         return calculateTotalPrice() * 0.90; //Apply 10% off (0.90 multiplier) the total price for the bundle
      } 
      else {                           //Otherwise
         return calculateTotalPrice(); //Return the full total price (no discount applied)
      }
   }
   
   public String[] getShelfLocation() { //Implementation of getShelfLocation from PhysicalProduct interface
      return this.shelfLocation; //Return the array of strings representing the shelf location
   }
   
   public void setShelfLocation(String[] newLocation) { //Implementation of setShelfLocation from PhysicalProduct interface
      this.shelfLocation = newLocation; //Set the shelf location array to the new location array
   }
   
   public String toString() { //Override toString method for displaying Electronics details
      return getName() + " (" + this.manufacturer + " " + this.model + ") - $" + getPrice() + " x " + getQuantity(); //Return a formatted string with product details
   }

}

class Book extends Product implements PhysicalProduct { //Concrete subclass inherits from Product and implements PhysicalProduct

   private String author;       //Assign private reference variable for book's author
   private String isbn;         //Assign private reference variable for book's ISBN
   private String[] shelfLocation; //Assign private reference variable for physical location in store

   public Book(String name, double price, int quantity, String author, String isbn, String[] shelfLocation) { //Argumented constructor for Book
 
      super(name, price, quantity); //Call parent constructor with basic product info
      this.author = author; //Assign the input author to the instance variable
      this.isbn = isbn; //Assign the input ISBN to the instance variable
      this.shelfLocation = shelfLocation; //Assign the input shelf location array to the instance variable
 
   }
   
   public String getAuthor() { //Getter method to return the author string
      return this.author;      //return author to caller
   } 
   public String getIsbn() { //Getter method to return the ISBN string
      return this.isbn;      //return isbn to caller
   } 

   public double calculateSalePrice(double salePercent) { //Implementation of sale price calculation
      //Apply a reduced effective discount on books (e.g., half the advertised sale)
      return calculateTotalPrice() * (1.0 - salePercent * 0.5); //Calculate total price after reduced percentage discount
   }

   public double calculateBundlePrice(int bundleSize) { //Implementation of bundle price calculation
      //Bundle discount: buy 3 or more, get 25% off the total bundle
      if (getQuantity() >= 3) { //If the quantity meets the minimum for a book bundle discount
          return calculateTotalPrice() * 0.75; //Apply 25% off (0.75 multiplier) for bundles of 3+
      } 
      else {                           //Otherwise
         return calculateTotalPrice(); //Return the full total price (no discount applied)
      }
   }
   
   public String[] getShelfLocation() { //Implementation of getShelfLocation from PhysicalProduct interface
      return this.shelfLocation; //Return the array of strings representing the shelf location
   }
   
   public void setShelfLocation(String[] newLocation) { //Implementation of setShelfLocation from PhysicalProduct interface
      this.shelfLocation = newLocation; //Set the shelf location array to the new location array
   }
   
   public String toString() { //Override toString method for displaying Book details
      return getName() + " by " + this.author + " (ISBN: " + this.isbn + ") - $" + getPrice() + " x " + getQuantity(); //Return a formatted string with book details
   }

}

class EBook extends Product implements DigitalProduct {
   
   private String author;       //Assign private reference variable for book's author
   private String isbn;         //Assign private reference variable for book's ISBN

   public EBook(String name, double price, int quantity, String author, String isbn) { //Argumented constructor for Book
  
      super(name, price, quantity); //Call parent constructor with basic product info
      this.author = author; //Assign the input author to the instance variable
      this.isbn = isbn; //Assign the input ISBN to the instance variable
  
   }
   
   public String getAuthor() { 
      return this.author; //Getter method to return the author string
   } 
   
   public String getIsbn() { //Getter method to return the ISBN string
      return this.isbn;
   } 
   
   public double calculateSalePrice(double salePercent) { //Implementation of sale price calculation
      return calculateTotalPrice() * (1.0 - salePercent * 0.5); //Calculate total price after reduced percentage discount
   }
   
   public String getActivation() {  //Implementation of getActivation method from DigitalProduct interface
                                    //So I wasted a hilarious amount of time getting way too fancy with this and ended up just dividing the date by a random number
                                    //I did happen upon the fact that Java has a package with a 'secure' random number generator that can't be reverse engineered
                                    //by the date.
                                    
      Date date = new Date();       //Initialize a new date object each time this is called
      Random seed = new Random();   //Initialize a new Random object with a new seed each time this is called
      
      return (date.getTime() / seed.nextInt(100)) + "";  //return the date in milliseconds divided by a random number from 0-99 as a string
      
   }

   public double calculateBundlePrice(int bundleSize) { //Implementation of bundle price calculation

      if (getQuantity() >= 3) { //If the quantity meets the minimum for a book bundle discount
          return calculateTotalPrice() * 0.75; //Apply 25% off (0.75 multiplier) for bundles of 3+
      } 
      else { //Otherwise
         return calculateTotalPrice(); //Return the full total price (no discount applied)
      }
      
   }

   public String toString() { //Override toString method for displaying Book details
      return getName() + " by " + this.author + " (ISBN: " + this.isbn + ") - $" + getPrice() + " x " + getQuantity(); //Return a formatted string with book details
   }
}

abstract class Payment { //Abstract class for different payment methods
   
   protected double amount; //Protected attribute for the amount of the payment
   
   public Payment(double amount) { //Constructor for the abstract payment class
      this.amount = amount; //Assign the input amount to the instance variable
   }
   
   public String toString() { //toString method for displaying the payment amount
      return String.format("Payment amount: $%.2f", amount); //Format the payment amount to two decimal places and return it
   }
   
}

class Paypal extends Payment { //Concrete payment method inherits from abstract Payment
   
   private String accountEMail; //Private Paypal specific attribute to hold the account email
   
   public Paypal(double amount, String accountEMail) { //Constructor for Paypal payment
      super(amount); //Call the parent constructor to set the amount
      this.accountEMail = accountEMail; //Assign the input email to the instance variable
   }
   
   public String toString() { //Override toString method for Paypal details
      return super.toString() + "\nMethod: Paypal\nAccount Email: " + this.accountEMail; //Return payment amount, method, and email
   }
   
}

class CreditDebit extends Payment { //Concrete payment method inherits from abstract Payment

   private String cardNumber;       //Private Credit/Debit card specific attribute for the card number
   private String cardExpiration;   //Private Credit/Debit card specific attribute for the expiration date
   private int CVV;                 //Private Credit/Debit card specific attribute for the CVV
   
   public CreditDebit(double amount, String cardNumber, String cardExpiration, int CVV) { //Constructor for Credit/Debit payment
   
      super(amount); //Call the parent constructor to set the amount
      this.cardNumber = cardNumber; //Assign the input card number to the instance variable
      this.cardExpiration = cardExpiration; //Assign the input expiration date to the instance variable
      this.CVV = CVV; //Assign the input CVV to the instance variable
   
   }
   
   public void setCardNumber(String cardNumber) {  //Setter method for card number
      this.cardNumber = cardNumber; //Update the card number
   }
   
   public void setCardExpiration(String cardExpiration) { //Setter method for card expiration
      this.cardExpiration = cardExpiration; //Update the card expiration date
   }
   
   public void setCVV(int CVV) { //Setter method for CVV
      this.CVV = CVV; //Update the CVV
   }
   
   public String toString() { //Override toString method for Credit/Debit details

      String maskedCard = "Card number: **** **** **** " + cardNumber.substring(12); //Create a masked card number string
      return super.toString() + "\nMethod: Credit/Debit Card\n" + maskedCard + "\nExpiration: " + cardExpiration; //Return payment amount, method, masked card, and expiration
   
   }

}

class ECheck extends Payment { //Concrete payment method inherits from abstract Payment

   private String routingNumber; //Private E-Check specific attribute for routing number
   private String accountNumber; //Private E-Check specific attribute for account number

   public ECheck(double amount, String routingNumber, String accountNumber) { //Constructor for E-Check payment
  
      super(amount); //Call the parent constructor to set the amount
      this.routingNumber = routingNumber; //Assign the input routing number to the instance variable
      this.accountNumber = accountNumber; //Assign the input account number to the instance variable
  
   }
   
   public String toString() { //Override toString method for E-Check details

      String maskedAccount = "***************" + accountNumber.substring(accountNumber.length() - 4); //Create a masked account number string (showing last 4 digits)
      return super.toString() + "\nMethod: E-Check\nRouting Number: " + routingNumber + "\nAccount Number: " + maskedAccount; //Return payment amount, method, routing number, and masked account
   
   }
}