//Program: CSC1060 Midterm - Simplified Craps
//Program Description: 

//Inputs: user input through keyboard, system time for random number seed.
//Outputs:

import java.util.Random; //imports the random number class for random number generations
import java.util.Scanner; //imports the scanner class for keyboard input

public class CSC1060_Midterm_Christopher {
   
   public static void titleScreen() {


      System.out.println();
      System.out.println("               @@ @@@                      ##      ####### ######## #######    ");                                          
      System.out.println("             @@           @@               ##      ##         ##    ##         ");               
      System.out.println("         @@                    @@          ##      #####      ##    #######    ");             
      System.out.println("      @     @@@@                   @@      ##      ##         ##         ##    ");              
      System.out.println("    @@@@@    @@@@              @@@@    @@  ####### #######    ##    #######    ");               
      System.out.println("    @     @@@                         @@@                                      ");           
      System.out.println("    @         @@@                   @@  @  ######  ##       #####  ##    ##    ");           
      System.out.println("       @@@        @@@            @@    @   ##   ## ##      ##   ##  ##  ##     ");           
      System.out.println("       @@@@@          @@@      @@      @   ######  ##      #######   ####      ");                                    
      System.out.println("   @    @@@              @@@@@@       @    ##      ##      ##   ##    ##       ");            
      System.out.println("   @                       @@@        @    ##      ####### ##   ##    ##       ");             
      System.out.println("   @                        @        @              @@ @@        @@@   @@@@    ");           
      System.out.println("   @        @@@@           @@    @   @           @                  @@    @    ");           
      System.out.println("   @        @@@@@          @    @@  @        @@                   @@       @   ");           
      System.out.println("   @          @@           @    @   @     @@ @@@@       @@@@   @@      @@@ @   ");           
      System.out.println("   @                      @        @   @@                   @@@        @@@ @   ");           
      System.out.println("    @                     @       @   @@      @  @   @@@@@@@@           @      ");           
      System.out.println("       @@        @@@@    @@     @      @                  @@@   @@       @  @  ");           
      System.out.println("          @@     @@@@@   @    @        @   @@               @  @@@@     @@@ @  ");           
      System.out.println("              @          @  @           @  @@@       @@@@   @   @@      @@@    ");           
      System.out.println("                 @      @  @            @   @@       @@@@   @@               @ ");           
      System.out.println("                    @@@@@@               @                   @   @@@     @@@ @ ");           
      System.out.println("                                                 @@@@        @@  @@@     @@@ @ ");           
      System.out.println(" #####  ######    ###   ######   ###  ##  @       @@@         @              @ ");          
      System.out.println("##   ## ##   ##  ## ##  ##   ## ## ## ##                      @    @@       @  ");           
      System.out.println("##      ##   ##  ## ##  ##   ## ##    ##   @  @@@              @  @@@     @    ");           
      System.out.println("##      ##   ## ##   ## ##   ## ##    ##    @  @@@      @@@@   @   @@   @      ");           
      System.out.println("##      ######  ####### ######   ###  ##     @           @@@   @@     @        ");           
      System.out.println("##      ##   ## ##   ## ##         ## ##       @@               @    @         ");           
      System.out.println("##   ## ##   ## ##   ## ##      ## ##                 @@@@      @@@@           ");           
      System.out.println(" #####  ##   ## ##   ## ##       ###  ##                     @@                ");                                      
      System.out.println("                                          By Eric Andrew Christopher");
      System.out.println();
      System.out.println("                   PLEASE TYPE YOUR NAME ON THE KEYBOARD,                      ");
      System.out.println("                          THEN PRESS ENTER TO START                            ");      
      System.out.println();
      
      return;
   }
   
   public static int statisticsUpdate(int[][] currentStatistics,int statsSize, int gameNum, int diceRoll1, int diceRoll2, int gameLoss, int gameWin, int doubleWin) {
   
      if (statsSize == currentStatistics[1].length) {
         return statsSize;
      }
      currentStatistics[statsSize][0] = gameNum;
      currentStatistics[statsSize][1] = diceRoll1;
      currentStatistics[statsSize][2] = diceRoll2;
      currentStatistics[statsSize][3] = gameLoss;
      currentStatistics[statsSize][4] = gameWin;
      currentStatistics[statsSize][5] = doubleWin;
      statsSize += 1;
      
      return statsSize;
   
   }
   
   public static int[] crapsRoll( int gameNumber, int currentPoints, int diceRoll1, int diceRoll2) {
      int diceSum = diceRoll1 + diceRoll2;
      int[] statisticsResults = new int[4];
      
      System.out.println("current points coming into of crapsRoll: " + currentPoints);
      
      int gameLoss = 0;
      int gameWin = 0;
      int doubleWin = 0;
      int pointsOut = currentPoints;
         
         if (diceSum == 2 || diceSum == 3 || diceSum == 12 && currentPoints == 0) {
            System.out.println("Craps! Sorry! You lose.");
            gameLoss = 1;
         }
         else if (diceSum == 7 || diceSum == 11 && currentPoints == 0) {
            System.out.println("Natural! Congratualations, you win!");
            gameWin = 1;
         }
         else if (currentPoints == 0) {
            System.out.println("A point is established.");
            pointsOut += 1;
         }
         else if (diceSum == 2 || diceSum == 3 || diceSum == 12 && currentPoints > 0) {
            System.out.println("Point is on! You're safe for now...");
         }
         else if (diceSum == 7 && currentPoints > 0) {
            System.out.println("Oooh, seven out! You lose.");
            pointsOut = 0;
         }
         else if (currentPoints > 0 && diceSum == currentPoints) {
            
         }
         
         statisticsResults[0] = pointsOut;
         statisticsResults[1] = gameLoss;
         statisticsResults[2] = gameWin;
         statisticsResults[3] = doubleWin;
         
         return statisticsResults;
      
   }   
   
   public static void printDiceRoll(int diceRoll1, int diceRoll2) {

      if (diceRoll1 == 1) {
         System.out.println("               ______     ");
         System.out.println("              |      |\\  ");
         System.out.println("              |  ##  | |  ");
         System.out.println("    1!        |______| |  ");
         System.out.println("               \\     \\ |");
         System.out.println("                \\_____\\|");
         System.out.println();
      }
      else if (diceRoll1 == 2) { 
         System.out.println("               ______     ");
         System.out.println("              |    ##|\\  ");
         System.out.println("              |      | |  ");
         System.out.println("    2!        |##____| |  ");
         System.out.println("               \\     \\ |");
         System.out.println("                \\_____\\|");
         System.out.println();
      } 
      else if (diceRoll1 == 3) {
         System.out.println("               ______     ");
         System.out.println("              |    ##|\\  ");
         System.out.println("              |  ##  | |  ");
         System.out.println("    3!        |##____| |  ");
         System.out.println("               \\     \\ |");
         System.out.println("                \\_____\\|");
         System.out.println();
      }
      else if (diceRoll1 == 4) {
         System.out.println("               ______     ");
         System.out.println("              |##  ##|\\  ");
         System.out.println("              |      | |  ");
         System.out.println("     4!       |##__##| |  ");
         System.out.println("               \\     \\ |");
         System.out.println("                \\_____\\|");
         System.out.println();
      }
      else if (diceRoll1 == 5) {
         System.out.println("               ______     ");
         System.out.println("              |##  ##|\\  ");
         System.out.println("              |  ##  | |  ");
         System.out.println("    5!        |##__##| |  ");
         System.out.println("               \\     \\ |");
         System.out.println("                \\_____\\|");
         System.out.println();
      }
      else if (diceRoll1 == 6) {
         System.out.println("               ______     ");
         System.out.println("              |##  ##|\\  ");
         System.out.println("              |##  ##| |  ");
         System.out.println("    6!        |##__##| |  ");
         System.out.println("               \\     \\ |");
         System.out.println("                \\_____\\|");
         System.out.println();
      }
      if (diceRoll2 == 1) {
         System.out.println("    ______  ");
         System.out.println("  /|      | ");
         System.out.println(" / |  ##  |        and 1!");
         System.out.println("|  |______| ");
         System.out.println("| /      / ");
         System.out.println("|/______/ ");
         System.out.println();
      } 
      else if (diceRoll2 == 2) {
         System.out.println("    ______  ");
         System.out.println("  /|    ##| ");
         System.out.println(" / |      |        and 2!");
         System.out.println("|  |##____| ");
         System.out.println("| /      / ");
         System.out.println("|/______/ ");
         System.out.println();
      }
      else if (diceRoll2 == 3) {
         System.out.println("    ______  ");
         System.out.println("  /|    ##| ");
         System.out.println(" / |  ##  |        and 3!");
         System.out.println("|  |##____| ");
         System.out.println("| /      / ");
         System.out.println("|/______/ ");
         System.out.println();
      }
      else if (diceRoll2 == 4) {
         System.out.println("    ______  ");
         System.out.println("  /|##  ##| ");
         System.out.println(" / |      |        and 4!");
         System.out.println("|  |##__##| ");
         System.out.println("| /      / ");
         System.out.println("|/______/ ");
         System.out.println();
      }
      else if (diceRoll2 == 5) {
         System.out.println("    ______  ");
         System.out.println("  /|##  ##| ");
         System.out.println(" / |  ##  |        and 5!");
         System.out.println("|  |##__##| ");
         System.out.println("| /      / ");
         System.out.println("|/______/ ");
         System.out.println();
      } 
      else if (diceRoll2 == 6) {
         System.out.println("    ______  ");
         System.out.println("  /|##  ##| ");
         System.out.println(" / |##  ##|        and 6!");
         System.out.println("|  |##__##| ");
         System.out.println("| /      / ");
         System.out.println("|/______/ ");
         System.out.println();
      } 
      
      System.out.println("That's " + (diceRoll1 + diceRoll2) + " total!");


      return;
   
   }

   public static void main(String[] args) {
   
   Scanner keyboardIn = new Scanner(System.in);
   Random sixSidedDie = new Random();
   
   final int MAX_ROWS = 1000;
   final int MAX_COLUMNS = 6;
      
   boolean exitGame = false;
   
   String playerName;
   
   
   int currentGame = 1;
   int currentPoint = 0;
   int diceOne;
   int diceTwo;
   int i = 0;
   
   int[][] statistics = new int[MAX_ROWS][MAX_COLUMNS];
   int[] statisticsCurrent = new int[4];
   
   titleScreen();
   
   playerName = keyboardIn.nextLine();
   
   System.out.println("Alright, " + playerName + " let's get rolling!");
   
   
      while (exitGame != true) {
      
         diceOne = sixSidedDie.nextInt(6) + 1;
         diceTwo = sixSidedDie.nextInt(6) + 1;
         
         
         printDiceRoll(diceOne, diceTwo);   
      
         statisticsCurrent = crapsRoll(currentGame, currentPoint, diceOne, diceTwo);
         
         currentPoint = statisticsCurrent[0];
         
         System.out.println("current points coming out of crapsRoll: " + currentPoint);
         
         statisticsUpdate(statistics, currentGame-1, currentGame, diceOne, diceTwo, statisticsCurrent[1] + statistics[currentGame - 2][3], statisticsCurrent[2] + statistics[currentGame - 2][4], statisticsCurrent[3]+statistics[currentGame - 2][5]);
      
      
         if (currentGame == 10) {
            exitGame = true;
         }
         currentGame += 1;
      
      }
      
               for (i = 0; i < currentGame; i++) {
            for (int j = 0; j < MAX_COLUMNS; j++) {
               System.out.print(statistics[i][j] + " ");
            }
            System.out.println();
         }
   }
}