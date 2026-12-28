//Program: Final Programing Project Christopher
//Program Description: An implementation of war that seeks to cover all of the core topics and learning outcomes of a first year programming course. Objects were created for decks, subdecks
//a card graphics builder, and a sessionStatistics logger that outputs the game results as a .txt file
//Inputs: The keyboard, the system when determining whether file paths and names are valid
//Outputs: The java console, and .txt files are output to the system as the program exits.


import java.util.Random;     //import Random class for random number generation while shuffling
import java.util.ArrayList;  //import ArrayList class for use in decks
import java.util.Scanner;    //import Scanner class for user input and string streams
import java.util.Date;       //import Date class to construct session statistics filenames
import java.io.File;         //import File class to create, open, and output .txt files
import java.io.FileWriter;   //import FileWriter class to write the final output to .txt
import java.io.IOException;  //import IOException class as it's needed for file creation

public class Final_PP_Christopher {  //Beginning of the public facing class for final project

   public static void main(String[] args) { //Beginning of main method
      
      Scanner keyboardInput = new Scanner(System.in); //Create a new scanner object called keyboardInput
      
      String userName = userNamePrompt(keyboardInput); //create a String for username and then call the userNamePrompt method
      
     
      WarGame currentGame = new WarGame(userName); //initialize a new WarGame object with the input userName to initialize decks and run the game;
      SessionStatistics userSession = new SessionStatistics(userName); //initialize a new SessionStatistics object to keep track of the entire session then output a warlog.txt
      
      Integer gameNumber = 1; //Initialize Integer value gameNumber to 1
      Integer roundNumber = 1; //Initialize Integer value roundNumber to 1
      
      do { //Run the loop at least once
         if (roundNumber == 1 || userSession.getWasWarDeclared() != 'W') { //If it's the first round of the game or war was not declared
         currentGame.playRound(gameNumber, roundNumber, keyboardInput, userSession); //run a normal round
         roundNumber++; //increment round number
         }
         else if (userSession.getWasWarDeclared() == 'W'){ //if war was declared
         currentGame.playWarRound(gameNumber, roundNumber, keyboardInput, userSession); //run a war round that repeats until a player wins
         roundNumber++; //increment round number
         }
         if(userSession.getLastRoundResult() == 'G') { //If the results string is one of the "Game Over:..." variants, it will detect this and try to start a new game
            gameNumber++; //increment the game number
            currentGame = new WarGame(userName); //initialize a new game with a freshly shuffled and dealt deck of cards
         }
         
      } while (userSession.getLastRoundResult() != 'S'); //continue loop until the Surrender string is detected
         
      userSession.endSession(); //Calls the endSession method to close streams and output the final results to the created log file

   }
   
   public static String userNamePrompt(Scanner keyboardInput) {
      String inputUserName;
      
      System.out.println("Please enter your userName and hit return.");

      inputUserName = keyboardInput.nextLine(); 
      
      return inputUserName;
   }
   

}

class CardPrinter { //CardPrinter is an object that constructs card graphics from code and a few pre-defined characters and translates the various formats used between classes
   
   private final byte COLUMN_LIMIT = 13; //Initialize final byte constant COLUMN_LIMIT for how wide each card should be in char-size
   private final byte ROW_LIMIT = 8;    //Initialize final byte constant ROW_LIMIT for how tall each card should be in char-size
   private final byte FACE_DOWN_LIMIT = 3; //Initialize final byte constant FACE_DOWN_LIMIT for printing the appropriate number of face down cards
   
   private final char CARD_BORDER = '|'; //Initialize final char constants to build the graphics out of including: card sides,
   private final char CARD_FRONT = '-';//card fronts,
   private final char CARD_BACK = '%'; // and card backs.
   
   private byte characterColumn; //Initialize reference variable characterColumn for loop iteration
   private byte characterRow;    //Initialize reference variable characterRow for loop iteration
   private byte cardIndex;  //Initialize reference variable cardIndex for loop iteration printing face down cards to string and printing all cards to console
   private String cardGraphics = ""; //Initialize empty string cardGraphics to store each card to be output
   
   private Scanner stringBuffer; //Initialize reference Scanner object stringBuffer to parse cardGraphics and format the final output
   
   public void printFaceUp(String inputCard) { //Method printFaceUp reads an input 6 bit binary value then builds and prints the appropriate card
   
      String[] faceAndSuitValues = faceSuitValueArray(inputCard); //Converts the 6 bit binary string into an array of 2 strings with {face value(hex), suit value(bin)}
      
      cardGraphics = ""; //empty cardGraphics from whatever previous operation
      
      for(characterRow = 0; characterRow < ROW_LIMIT; characterRow++){ //for each row
         for (characterColumn = 0; characterColumn < COLUMN_LIMIT; characterColumn++) { //for each column
            if(characterColumn == 0 || characterColumn == (COLUMN_LIMIT - 1)) { //If it's the leftmost or rightmost column
               cardGraphics = cardGraphics.concat(Character.toString(CARD_BORDER)); //append a card border char to the graphic string
            }
            else if (characterRow == 0 || characterRow == (ROW_LIMIT - 1)) { //if it's the top or bottom row
               cardGraphics = cardGraphics.concat(Character.toString(CARD_BORDER)); //append a card border char to the graphic string
            }
            else if ((characterRow == 2 && characterColumn == 2) || (characterRow == ROW_LIMIT - 3 && characterColumn == COLUMN_LIMIT - 3)) { //If the current coordinates are at the top left or bottom right corner
               cardGraphics = cardGraphics.concat(getFaceValue(faceAndSuitValues[0])); //append the appropriate face value char to the graphic string
            }
            else if ((characterRow == ROW_LIMIT - 3 && characterColumn == 2) || (characterRow == 2 && characterColumn == COLUMN_LIMIT - 3)) { //If the current cooordinates are at the top right or bottom left corner
               cardGraphics = cardGraphics.concat(getSuitValue(faceAndSuitValues[1])); //append the appropriate suit value char to the graphic string
            }
            else { //Otherwise
               cardGraphics = cardGraphics.concat(Character.toString(CARD_FRONT)); //append the card front char to the graphic string
            }
         }
         cardGraphics = cardGraphics.concat(" "); //seperate each row with a space
      }
      
      stringBuffer = new Scanner(cardGraphics); //assign the complete graphic string to the reference stringBuffer Scanner object
      

      System.out.println(); 
      for(characterRow = 0; characterRow < ROW_LIMIT; characterRow++) { //For each row
         System.out.print(stringBuffer.next() + "\n"); //Output the next portion of the graphic string in the buffer until a \s character is reached
      } 
      
      
      return; //return control to caller
   }
   
   public void printOneUpThreeDown(String inputCard) { //Method printOneUpThreeDown reads an input 6 bit binary value then builds and prints the appropriate face up card
                                                       //and three generic face down cards (this information is only relevant to the game isn't relevent to the cardPrinter object's function)
   
      String[] faceAndSuitValues = faceSuitValueArray(inputCard); //Converts the 6 bit binary string into an array of 2 strings with {face value(hex), suit value(bin)}
      
      cardGraphics = ""; //empty cardGraphics from whatever previous operation
      
      for(characterRow = 0; characterRow < ROW_LIMIT; characterRow++){ //for each row
         for(cardIndex = 0; cardIndex < FACE_DOWN_LIMIT + 1; cardIndex ++) {
            for (characterColumn = 0; characterColumn < COLUMN_LIMIT; characterColumn++) { //for each column
               if(characterColumn == 0 || characterColumn == (COLUMN_LIMIT - 1)) { //If it's the leftmost or rightmost column
                  cardGraphics = cardGraphics.concat(Character.toString(CARD_BORDER)); //append a card border char to the graphic string
               }
               else if (characterRow == 0 || characterRow == (ROW_LIMIT - 1)) { //if it's the top or bottom row
                  cardGraphics = cardGraphics.concat(Character.toString(CARD_BORDER)); //append a card border char to the graphic string
               }
               else if (cardIndex == 0 && ((characterRow == 2 && characterColumn == 2) || (characterRow == ROW_LIMIT - 3 && characterColumn == COLUMN_LIMIT - 3))) { //If the current coordinates are at the top left or bottom right corner
                  cardGraphics = cardGraphics.concat(getFaceValue(faceAndSuitValues[0])); //append the appropriate face value char to the graphic string
               }
               else if (cardIndex == 0 && ((characterRow == ROW_LIMIT - 3 && characterColumn == 2) || (characterRow == 2 && characterColumn == COLUMN_LIMIT - 3))) { //If the current cooordinates are at the top right or bottom left corner
                  cardGraphics = cardGraphics.concat(getSuitValue(faceAndSuitValues[1])); //append the appropriate suit value char to the graphic string
               }
               else if (cardIndex != 0) {
                  cardGraphics = cardGraphics.concat(Character.toString(CARD_BACK)); //For every other card fill the inside of the borders with the card back char
               }
               else { //Otherwise
                  cardGraphics = cardGraphics.concat(Character.toString(CARD_FRONT)); //append the card front char to the graphic string
               }
            }
            cardGraphics = cardGraphics.concat(" "); //seperate each row with a space
         }
      }      
                                                
       
      
      stringBuffer = new Scanner(cardGraphics); //assign the complete graphic string to the reference stringBuffer Scanner object
      

      System.out.println(); 
      for(characterRow = 0; characterRow < ROW_LIMIT; characterRow++) { //For each row
         for(cardIndex = 0; cardIndex < FACE_DOWN_LIMIT + 1; cardIndex++) { //and for each card (face up and down included)
            System.out.print(stringBuffer.next() + "\s"); //Output the next portion of the graphic string in the buffer until a \s character is reached
         }
         System.out.println();
      } 
      System.out.println(cardTitle(inputCard));
      
      
      return; //return control to caller
   }
   
   
   public String getSuitValue(String binarySuitValue) {
      String outputSuitString = "";
      if (binarySuitValue.equals("00")) {
         return "H";
      }
      else if (binarySuitValue.equals("01")) {
         return "D";
      }
      else if (binarySuitValue.equals("10")) {
         return "S";
      }
      else {
         return "C";
      }
      
   }
   
   public String getFaceValue(String hexFaceValue) {
      String outputFaceString = ""; //Initialize reference variable outputFaceString for the hex to face symbol conversion
      byte decimalRepresentation; //Initialize reference variable decimalRepresentation
      
      if ((byte)(hexFaceValue.charAt(0) - '0') > 9) { //If the hexValue is greater than 9
         decimalRepresentation = (byte)(hexFaceValue.charAt(0) - '0' - 7); //Jump over the 'punctiation gap' between numbers and letters in the ASCII table then subtract '0' (literally 48)
      }
      else { //otherwise
         decimalRepresentation = (byte)(hexFaceValue.charAt(0) - '0'); //subtract '0' (literally 48)
      }
      
      switch (decimalRepresentation) {  //Then a switch statement determines which corresponding face symbol to return
         case 0:                        //Aces are high, so they get the highest value, 10 is referred to as T just to save headache with the CardPrinter
            outputFaceString = "2";
            break;
         case 1:
            outputFaceString = "3";
            break;
         case 2:
            outputFaceString = "4";
            break;
         case 3:
            outputFaceString = "5";
            break;
         case 4:
            outputFaceString = "6";
            break;
         case 5:
            outputFaceString = "7";
            break;
         case 6:
            outputFaceString = "8";
            break;
         case 7:
            outputFaceString = "9";
            break;
         case 8:
            outputFaceString = "T";
            break;
         case 9:
            outputFaceString = "J";
            break;
         case 10:
            outputFaceString = "Q";
            break;
         case 11:
            outputFaceString = "K";
            break;
         case 12:
            outputFaceString = "A";
            break;
      }
      
      return outputFaceString;
   } 
   
   public String[] faceSuitValueArray(String inputCard) { //Method that parses the 6 bit string into a string array with a hex number representing face value, and the remaining bits for suit
      
      final byte MAX_ARRAY_ENTRIES = 2;
      
      String[] seperatedValues = new String[MAX_ARRAY_ENTRIES];
      
      String binaryFaceValue = inputCard.substring(2,6);
      seperatedValues[1] = inputCard.substring(0,2);
      
      byte bitToRemove;
      byte decValue = 0;
      char hexValue;
      
      while( binaryFaceValue.length() > 0) { //While there is still characters in the binary String
         bitToRemove = (byte)(binaryFaceValue.charAt(binaryFaceValue.length()- 1) - '0');          //Assign bitToRemove with the last bit of the binary representation
         decValue = (byte)(decValue + bitToRemove * Math.pow(2, 4 - binaryFaceValue.length())); //convert each digit to a cummulative decimal sum
         binaryFaceValue = binaryFaceValue.substring(0, binaryFaceValue.length()- 1);                 //Assign binaryString with the substring missing the last character
      }

      if(decValue > 9) {                  //If the decimal conversion is greater than 9
         decValue = (byte)(decValue + 7); //Add 7 to skip over the special character gap between 0-9 and A,B,C...
      }

      seperatedValues[0] = Character.toString((char)(decValue + '0'));      //Add the literal value 48 to decValue then cast as char

      return seperatedValues;
      
   }
   
   public String cardTitle(String inputCard) { //method cardTitle translates the 6 bit binary string into the full title of the card, i.e. "ace of spades"
   
      String outputTitleString = ""; //Initialize reference variable outputFaceString for the hex to face symbol conversion
      String[] cardValues = faceSuitValueArray(inputCard); 
      String hexFaceValue = cardValues[0]; 
      byte decimalRepresentation; //Initialize reference variable decimalRepresentation
      
      if ((byte)(hexFaceValue.charAt(0) - '0') > 9) { //If the hexValue is greater than 9
         decimalRepresentation = (byte)(hexFaceValue.charAt(0) - '0' - 7); //Jump over the 'punctiation gap' between numbers and letters in the ASCII table then subtract '0' (literally 48)
      }
      else { //otherwise
         decimalRepresentation = (byte)(hexFaceValue.charAt(0) - '0'); //subtract '0' (literally 48)
      }
      
      switch (decimalRepresentation) {   //Assign the appropriate face value symbol with the appropriate number of preceding spaces to outputTitleString
         case 0:
            outputTitleString = "    2";
            break;
         case 1:
            outputTitleString = "    3";
            break;
         case 2:
            outputTitleString = "    4";
            break;
         case 3:
            outputTitleString = "    5";
            break;
         case 4:
            outputTitleString = "    6";
            break;
         case 5:
            outputTitleString = "    7";
            break;
         case 6:
            outputTitleString = "    8";
            break;
         case 7:
            outputTitleString = "    9";
            break;
         case 8:
            outputTitleString = "   10";
            break;
         case 9:
            outputTitleString = " Jack";
            break;
         case 10:
            outputTitleString = "Queen";
            break;
         case 11:
            outputTitleString = " King";
            break;
         case 12:
            outputTitleString = "  Ace";
            break;
      }
      
      outputTitleString = outputTitleString.concat(" of "); //concatanate " of " to the title
      
      if (cardValues[1].equals("00")){                               //if the suitvalue is 00
         outputTitleString = outputTitleString.concat("Hearts  ");   //suit is hearts
      }
      else if (cardValues[1].equals("01")){                          //if the suitvalue is 01
         outputTitleString = outputTitleString.concat("Diamonds");   //suit is diamonds
      }
      else if (cardValues[1].equals("10")){                          //if the suitValue is 10
         outputTitleString = outputTitleString.concat("Spades  ");   //suit is Spades
      }
      else {                                                         //if the suitValue is 11
         outputTitleString = outputTitleString.concat("Clubs   ");   //suit is Clubs
      }
      
      
      
      return outputTitleString; //return the card title string to caller
      
   }
   
}

class SessionStatistics { //Class Session Statistics
   
   private final byte OUTPUT_STRINGS = 6;       //final byte variable for how wide the statistics output should be
   private final int OVERSIZED_ARRAY_MAX = 1000; //final in variable for oversize array
   
   private byte stringIndex;           //reference variable for indexing through strings during iteration
   private int statisticRowIndex;      //reference varaible for indexing through rows during iteration
   private int statisticColumnIndex;   //reference variable for indexing throught he columns while adding information
   private int currentRowIndex;        //next unfilled row in the oversized array
   
   private Scanner dateParser;         //dateParser object initialized for use as a string stream
   private String userName;            //Initialize reference string userName
   private String outputLine;          //Initialize reference string outputline
   private String fileName = "";       //Initialize reference string fileName as empty
   private String[][] outputStatistics = new String[OVERSIZED_ARRAY_MAX][OUTPUT_STRINGS]; //Create the oversized array that will store statistics
   private Date sessionDate = new Date();
   private File sessionStatsTXT;
   private FileWriter fileOutputStream;
   
   public SessionStatistics(String inputUserName) { //This is the default constructor for sessionStatistics
      
      this.currentRowIndex = 0;
      
      fileName = sessionDate.toString();
      
      for (stringIndex = 0; stringIndex < fileName.length(); stringIndex++) {
         
         if(fileName.charAt(stringIndex) == '\s' || fileName.charAt(stringIndex) == ':') {
            fileName = fileName.substring(0, stringIndex).concat("." + fileName.substring(stringIndex + 1, fileName.length()));
         }
         
      }
      
      userName = inputUserName;
      fileName = fileName.concat("." + userName + ".txt");
      try {
      System.out.println(fileName);
      sessionStatsTXT = new File(fileName);
       if(sessionStatsTXT.createNewFile()) {       //if the file was created
         //System.out.println("file created");     
       }
       else {                                      //otherwise if no errors are thrown
         //System.out.println("file not created");
       }
      } catch (IOException openError) {                    //If an exception is thrown
         //System.out.println("Exception thrown")   
         openError.printStackTrace();                      //Print statements commented out and only used for testing purposes. 
      }
   }
   
   public void addRound(String[] inputRound) {
      
      for (statisticColumnIndex = 0; statisticColumnIndex < OUTPUT_STRINGS; statisticColumnIndex++) {
         this.outputStatistics[currentRowIndex][statisticColumnIndex] = inputRound[statisticColumnIndex];
      }
      this.currentRowIndex++;
      return;
   
   }
   
   
   public char getLastRoundResult() {
         return this.outputStatistics[currentRowIndex - 1][5].charAt(0);

   }
   
   public char getWasWarDeclared() {
      return this.outputStatistics[currentRowIndex - 1][4].charAt(0);
   }
   
   public void endSession() {
      
      
      try{
         fileOutputStream = new FileWriter(sessionStatsTXT);
         
         
         for(statisticRowIndex = 0; statisticRowIndex < currentRowIndex; statisticRowIndex++) {
         outputLine = "";
            for (statisticColumnIndex = 0; statisticColumnIndex < OUTPUT_STRINGS; statisticColumnIndex++) {
               outputLine = outputLine.concat(outputStatistics[statisticRowIndex][statisticColumnIndex] + ", ");
            }
         
         fileOutputStream.write(outputLine + "\n");
      }
      
      fileOutputStream.close();
      } catch (IOException writeError) {
         writeError.printStackTrace();
      }
      


      
      return;
   }
   

}

class WarGame {
      
      private final byte MAX_WAR_PILE = 52;
      private final byte CARDS_DRAWN_FOR_WAR = 4;
      
      private byte cardIndex;
      
      private Random numberPicker = new Random(); //Initialize new random object called numberPicker in reference to 
                                          //picking objects out of a bag in the combinatorial sense.
      private CardPrinter consoleCardOutput = new CardPrinter(); //Initialize a new CardPrinter object to build strings and output them using a string stream
      private CardDeck test = new CardDeck();     
      private WarDeck humanPlayer = new WarDeck();
      private WarDeck computerPlayer = new WarDeck();
      
      
      private Integer currentRound;
      private String userName;
      private String playerCard;
      private String computerDrawnCard;
      private String playerDrawnCard;
      private String winningPlayer;
      
      public WarGame(String inputUserName) {
         this.userName = inputUserName;
         test.shuffleDeck(numberPicker);
         for(int i = 0; i < 52; i++) {
            if( i % 2 == 0) {
               humanPlayer.addCardToDeck(test.drawTopCard());
            }
            else{
               computerPlayer.addCardToDeck(test.drawTopCard());
            }
         }
      }
      
      public void playRound (Integer gameNumber, Integer roundNumber, Scanner keyboardInput, SessionStatistics userSession) {
         String[] playerCardValues;    //Reference string array for the Face and Suit value method from CardPrinter for human player
         String[] computerCardValues;  //Reference string array for the computer face and suit values like above
         

         String[] roundStatistics = new String[6];                            //Here we create the placeholder String array for statistics
         roundStatistics[0] = "Game #".concat(gameNumber.toString());         //add a game# entry
         roundStatistics[1] = "Round #".concat(roundNumber.toString());       //add a round# entry
         
         playerDrawnCard = humanPlayer.drawTopCard();       //human player draws the top card
         computerDrawnCard = computerPlayer.drawTopCard();  //computer player draws the top card
         
         roundStatistics[2] = userName.concat("'s card: " + consoleCardOutput.cardTitle(playerDrawnCard)); //values for both cards are printed into the next two roundStatistics entries
         roundStatistics[3] = "Computer's card: ".concat(consoleCardOutput.cardTitle(computerDrawnCard));
         
         
         consoleCardOutput.printFaceUp(computerDrawnCard); //uses the CardPrinter object to print the computer's card
         System.out.println();
         consoleCardOutput.printFaceUp(playerDrawnCard); //uses the CardPrinter object to print the player's card
         
         playerCardValues = consoleCardOutput.faceSuitValueArray(playerDrawnCard);    //gets the string array for face and suit values and assigns it to the reference variables
         computerCardValues = consoleCardOutput.faceSuitValueArray(computerDrawnCard);//for human and computer player
         
         if(playerDrawnCard.charAt(2) == computerDrawnCard.charAt(2) && playerDrawnCard.charAt(3) == computerDrawnCard.charAt(3) && playerDrawnCard.charAt(4) == computerDrawnCard.charAt(4) && playerDrawnCard.charAt(5) == computerDrawnCard.charAt(5)) { //If all of the bits match, there's no need for further conversion
            System.out.println("WAR DECLARED!");
            roundStatistics[4] = "WAR DECLARED!";
         }
         else if (computerCardValues[0].charAt(0) > playerCardValues[0].charAt(0)) { //If the hex face value of the computer card is greater than the player card
            
            if (humanPlayer.size() == 0) { //If the other player's deck is empty
               roundStatistics[4] = "Game over: Computer wins"; //add the result to the array and don't bother with the decks anymore
               System.out.println("Game over: Computer wins");
            }
            else {
               roundStatistics[4] = "Computer wins";  //add the result to the array and
               computerPlayer.addCardToBottom(playerDrawnCard); //add the other player's card to the bottom of the deck
               System.out.println("Computer wins");
            }
         }
         else {
            if (computerPlayer.size() == 0) { //If the other player's deck is empty
               System.out.println("Game over: " + userName.concat(" wins"));
               roundStatistics[4] = "Game over: " + userName.concat(" wins"); //add the result to the array and don't bother with the decks anymore
            }
            else {
               System.out.println(userName.concat(" wins"));
               roundStatistics[4] = userName.concat(" wins"); //add the result to the array and
               humanPlayer.addCardToBottom(computerDrawnCard);//add the other player's card to the bottom of the deck
            }
         }
         
         roundStatistics[5] = surrenderPrompt(keyboardInput);
         
         userSession.addRound(roundStatistics);
         return;
      }

      public void playWarRound (Integer gameNumber, Integer roundNumber, Scanner keyboardInput, SessionStatistics userSession) {
      
         String[] playerCardValues;
         String[] computerCardValues;
         ArrayList<String> playerFaceDownCards = new ArrayList<String>(MAX_WAR_PILE);
         ArrayList<String> computerFaceDownCards = new ArrayList<String>(MAX_WAR_PILE);
         this.currentRound = roundNumber;
         
         boolean continuingWar = false;            //Initialize a boolean continuingWar for if there is another tie
         String[] roundStatistics = new String[6];
         
         do { //Do at least once

            roundStatistics[0] = "Game #".concat(gameNumber.toString());   //Assign the first two entries with
            roundStatistics[1] = "Round #".concat(roundNumber.toString()); //game# and round#
            
            playerDrawnCard = humanPlayer.drawTopCard();      //Both players draw one card from their deck
            computerDrawnCard = computerPlayer.drawTopCard();

            for (cardIndex = 0; cardIndex < CARDS_DRAWN_FOR_WAR - 1; cardIndex++) { //Until there are three face down cards
               playerFaceDownCards.add(humanPlayer.drawTopCard());      //Draw the additional cards into the playerFaceDownCards arrayList
               computerFaceDownCards.add(computerPlayer.drawTopCard()); //Draw the additional cards into the computerFaceDownCards arraylist
            }
            
            roundStatistics[2] = userName.concat("'s card: " + consoleCardOutput.cardTitle(playerDrawnCard)); //Append the drawn cards to the roundStatistics array
            roundStatistics[3] = "Computer's card: ".concat(consoleCardOutput.cardTitle(computerDrawnCard));  //in entry 2 and 3 respectively
            
            
            consoleCardOutput.printOneUpThreeDown(computerDrawnCard);    //Output the drawn card and three generic face down cards using the CardPrinter
            System.out.println();
            consoleCardOutput.printOneUpThreeDown(playerDrawnCard);     //Output the drawn card and three generic face down cards using the CardPRinter
            
            playerCardValues = consoleCardOutput.faceSuitValueArray(playerDrawnCard);
            computerCardValues = consoleCardOutput.faceSuitValueArray(computerDrawnCard);
            
            if(playerDrawnCard.charAt(2) == computerDrawnCard.charAt(2) && playerDrawnCard.charAt(3) == computerDrawnCard.charAt(3) && playerDrawnCard.charAt(4) == computerDrawnCard.charAt(4) && playerDrawnCard.charAt(5) == computerDrawnCard.charAt(5)) {
               roundStatistics[4] = "WAR CONTINUES!"; //War continues if the player doesn't surrender
               System.out.println("WAR CONTINUES!");
               
               roundStatistics[5] = surrenderPrompt(keyboardInput); //call the surrender prompt
               if(roundStatistics[5].charAt(0) != 'S') { //If surrender is not  true

                  
                  continuingWar = true; //contiuingwar is true
                  
                  userSession.addRound(roundStatistics); //update the roundstatistics
                  
                  currentRound++; //increment round
               
               }      
                 
            }
            else if (computerCardValues[0].charAt(0) > playerCardValues[0].charAt(0)) {
               if(humanPlayer.size() == 0) {
                  System.out.println("Game Over: Computer wins");
                  roundStatistics[4] = "Game Over: Computer wins"; 
                  continuingWar = false;
               }
               else {
                  System.out.println("Computer wins");
                  roundStatistics[4] = "Computer wins"; 
                  computerPlayer.addCardToBottom(playerDrawnCard);  
                  
                  for (cardIndex = 0; cardIndex < playerFaceDownCards.size() - 1; cardIndex++) {
                  
                     computerPlayer.addCardToBottom(playerFaceDownCards.get(cardIndex));
                  }
                  continuingWar = false;
               }
               continue;
            }
            else {
               if(computerPlayer.size() == 0) {
                  System.out.println("Game Over:" + userName.concat(" wins"));
                  roundStatistics[4] = "Game Over:" + userName.concat(" wins"); 
                  continuingWar = false;
               }
               else {
                  System.out.println(userName.concat(" wins"));
                  roundStatistics[4] = userName.concat(" wins");  
                  humanPlayer.addCardToBottom(computerDrawnCard);
                                       
                  for (cardIndex = 0; cardIndex < computerFaceDownCards.size() - 1; cardIndex++) {
                  
                     humanPlayer.addCardToBottom(computerFaceDownCards.get(cardIndex));
                  }
                  continuingWar = false;
               }
               continue;
            
            }
         } while(continuingWar == true);
         
         roundStatistics[5] = surrenderPrompt(keyboardInput);
         
         userSession.addRound(roundStatistics);

         
         return;
      }
      
   
      public String surrenderPrompt(Scanner keyboardInput) { //beginning of the surrenderPrompt method which has the scanner object from main passed into it. 
      
         String userInput = "!";
         String outputResult = "";
         
         System.out.println("Would you like to play again?"); //Prompts user if they would like to play another game of craps.
         System.out.println("Type Y/N and hit enter."); //prompts user to enter either y or n then hit enter for yes or no respectively
         
         
         boolean isContinuing = true; //Boolean is initalized as true primarily because compilation errors.
         
         while(isContinuing == true) { //While loop to check if the user actually entered y/Y/n/N.
            userInput = keyboardInput.next(); //Checks for the next line entered by the user
            if ((userInput.charAt(0) == 'y') || userInput.charAt(0) == 'Y'){ //if the input was y/Y then
               isContinuing = true; //Play again is true so,
               outputResult = "Continuing"; //output that the player is surrendering
               break; //exit the loop and play again.
            }
            else if ((userInput.charAt(0) == 'n') || userInput.charAt(0) == 'N') { //if the input was n/N then
               isContinuing = false; //isContinuing is false so,
               outputResult = "Surrendering"; //output that the player is surrendering
               break; //exit the loop and quite the game.
            }
            else { //otherwise.
               System.out.println("error, try again"); //invalid input, prompt user to enter another character.
               continue; //return to scan for next
            }
         }
         return outputResult; //Return the boolean value of isContinuing to where the call was made.
      
      } //end of the surrenderPrompt method
}

class CardDeck { 
   
   //Constants
   protected final byte MAX_DECK_SIZE = 52; //Assign final byte constant MAX_DECK_SIZE with 52
   protected final byte WORD_SIZE = 6;      //Assign final byte constant WORD_SIZE with 6
   protected final byte SUITS_PER_DECK = 4; //Assign final byte constant SUITS_PER_DECK with 4
   protected final byte CARDS_PER_SUIT = 13;//Assign final byte constant CARDS_PER_SUIT with 13
   //Primatives
   protected byte cardIndex;        //Initialize reference byte variable cardIndex
   protected byte bitIndex;         //Initialize reference byte variable bitIndex
   protected byte currentDeckSize;  //Initialize reference byte variable currentDeckSize.
   //Non-Primatives,
   //Arrays & Objects
   protected ArrayList<String> deckList = new ArrayList<String>(MAX_DECK_SIZE);

   
   public CardDeck() { //Beginning of card deck class constructor.
      currentDeckSize = MAX_DECK_SIZE; //initialized currentDeckSize to Max_Deck_Size
      
      for(cardIndex = 0; cardIndex < MAX_DECK_SIZE; cardIndex++) { //for each card in the deck
         
         byte cardValue = cardIndex;                           //assigns the current index to cardvalue
         byte faceValue = (byte)(cardValue % CARDS_PER_SUIT);  //assigns cardValue % 13 to faceValue after casting as byte
         byte suitValue = (byte)(cardValue % SUITS_PER_DECK);  //assigns cardValue % 4 to suitValue after casting as byte
         
         String binaryString = "";                    //Initialize binaryString to an empty string
         byte[] binaryArray = new byte[WORD_SIZE];    //Initialize a new byte array with the selected word width (6 referring to 6 bits here with indicies 0-5)
         
         
         for(bitIndex = 0; bitIndex < WORD_SIZE; bitIndex++) { //For each of the six bits

            if(bitIndex >= 0 && bitIndex <= 3) {                  //if bitIndex is on bit 0-3
                  binaryArray[bitIndex] = (byte)(faceValue % 2);  //assign binaryArray index bitIndex with faceValue % 2
                  faceValue = (byte)(faceValue / 2);              //Divide faceValue by 2, resulting in a binary representation of faceValue in bits 0-3
            }
            else if (bitIndex > 3 && bitIndex < 6) {              //Otherwise, if bitIndex is on bit 4 or 5
                  binaryArray[bitIndex] = (byte)(suitValue % 2);  //assign binaryArray index bitIndex with faveValue % 2
                  suitValue = (byte)(suitValue / 2);              //Divide suitValue by 2, resulting in a binary representation of suitValue in bits 4 and 5.
            }
         }
         
         for (bitIndex = WORD_SIZE - 1; bitIndex >= 0; bitIndex--) { //iterating through the binaryArray backwards for formatting preference
            
            if(binaryArray[bitIndex] == 1) {                                  //if the value at bitIndex is 1
               binaryString = binaryString.concat(Character.toString('1'));   //append a '1' to the binaryString
            }
            
            else if (binaryArray[bitIndex] == 0) {                            //otherwise if the value at bitIndex is 0
               binaryString = binaryString.concat(Character.toString('0'));   //append a '0' to the binaryString
            }
         
         }
         
         deckList.add(binaryString); //Add the completed string to the deck as a 6 character binary string.
      }
   }
   
   public void shuffleDeck(Random cardPicker) {
      
      byte pickedCard; //Initialize byte reference variable for picked card.
      String cardToShuffle; //Initialize String reference variable to hold picked card
      
      for(cardIndex = 0; cardIndex < MAX_DECK_SIZE; cardIndex++) { //For each card in the deck
         pickedCard = (byte)cardPicker.nextInt(52); //Select a random index from 0-51
         cardToShuffle = this.deckList.get(pickedCard); //assign cardToShuffle with the string at index pickedCard
         this.deckList.remove(pickedCard); //remove the card at index pickedCard from the list
         this.deckList.add(cardToShuffle); //Add the removed card to the end of the list.
      }
      
      return; //return control to the caller
   
   }
   
   public String binaryFaceValueAt(byte inputCardIndex) {      //Getter method for the binary substring containing faceValue
      return this.deckList.get(inputCardIndex).substring(2,6); //Returns a substring from index 2-5 from the string representing each card's face value
   }
   
   public String binarySuitValueAt(byte inputCardIndex) {      //Getter method for the bianry substring containing suitValue
      return this.deckList.get(inputCardIndex).substring(0,2); //Returns a substring from index 0-1 containing the string representing each card's suit
   }
   
   public char hexFaceValueAt(byte inputCardIndex) { //Getter method that returns a hexadecimal representation of the substring representing faceValue
      
      String binaryString = binaryFaceValueAt(inputCardIndex); 
      byte bitToRemove;
      byte decValue = 0;
      char hexValue;
      
      while( binaryString.length() > 0) { //While there is still characters in the binary String
         bitToRemove = (byte)(binaryString.charAt(binaryString.length()- 1) - '0');          //Assign bitToRemove with the last bit of the binary representation
         decValue = (byte)(decValue + bitToRemove * Math.pow(2, 4 - binaryString.length())); //convert each digit to a cummulative decimal sum
         binaryString = binaryString.substring(0, binaryString.length()- 1);                 //Assign binaryString with the substring missing the last character
      }

      if(decValue > 9) {                  //If the decimal conversion is greater than 9
         decValue = (byte)(decValue + 7); //Add 7 to skip over the special character gap between 0-9 and A,B,C...
      }

      return (char)(decValue + '0');      //Add the literal value 48 to decValue then cast as char
   }
   

   
   
   public String drawTopCard() { //method to draw the top card on the deck (The last index is presumed to be the 'top' and the first index presumed to be the 'bottom')
      
      if(currentDeckSize > 0) {
      
         String removedCard;
         
         removedCard = this.deckList.get(currentDeckSize - 1);
         this.deckList.remove(currentDeckSize - 1);
         currentDeckSize -= 1;
         return removedCard;
      }
      else {
         return "Out of Cards."; //This will likely only execute in the subclasses derived from this class and was used here for testing
      }
   }
   
   public void printDeck() {
      for(cardIndex = 0; cardIndex < currentDeckSize; cardIndex++) {
         System.out.print(this.deckList.get(cardIndex) + " |");
      }
      System.out.println();
      return;
   }
}

class WarDeck extends CardDeck {

   
   public WarDeck() {
      initializeWarDeck();
   }
   
   public void initializeWarDeck() {
      while(this.deckList.size() > 0){
         this.deckList.remove(this.deckList.size()-1);         
      }
      this.currentDeckSize = 0;
   }
   
   public void addCardToDeck(String inputCard) {
      this.deckList.add(inputCard);
      this.currentDeckSize += 1;
   }
   
   public void addCardToBottom(String inputCard) {
      this.deckList.add(0, inputCard);
      this.currentDeckSize += 1;
   }
   
   public byte size() {
      return this.currentDeckSize;
   }

}