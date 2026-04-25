import java.util.Scanner;
import java.util.Random;
public class Main {
    //doubles in the main so all methods can read
    static double playerWins;
    static double cpuWins;
    public static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int option;
        char continueOption;
        Random ran = new Random();
        int rand = ran.nextInt(100) + 1;
        //do while contains the code mostly printlns to create the game
        do {
            System.out.println("**************Difficult**************");
            System.out.println("Beginner (5 Guesses).......... Enter 1");
            System.out.println("I'm Competitive (10 Guesses).. Enter 2");
            System.out.println("I'm a Pro (20 Guesses)........ Enter 3");
            System.out.println("**************Difficult**************");
            System.out.println();
            System.out.println("*************Scoreboard**************");
            System.out.println("User Wins: " + playerWins);
            System.out.println("Cpu Wins: " + cpuWins);
            System.out.println("*************************************");

            option = input.nextInt();
            //switch to give the user options of which game to play
            //breaking out of each so it doesnt play into the next switch
            switch (option) {
                case 1:
                    rookie(rand);
                    break;
                case 2:
                    comp(rand);
                    break;
                case 3:
                    pro(rand);
                    break;
            }
            //option to play a game using continueoption
            System.out.println("Would you like to play again? (y/n)");
            continueOption = input.next().charAt(0);

        } while (continueOption == 'y');
    }
//The three methods used belows are pretty much the same other than the output of cpu guesses
    //first start by making a new random as the cpu guess
    //the two booleans are made so when = to true the do while will end
    //inside the do while loop the first if else loop is made to check the users guess
    //if the user guesses correctly it will turn the userwon boolean true and exit out of the loop
    //then it will add 1 to the double up top and adding to the score board.
    //then i implemented a for loop containing the cpu part of the guessing
    //the cpu is to guess 5,10, or 20 times
    //the cpu can only guess 1-100
    //the cpu's guess then goes through an if statment if its not correct then it prints not correct
    //if it is it will do the same as the user

    public static void rookie(int rand) {
        Random cpu = new Random();
        boolean cpuWon = false;
        boolean userWon = false;


        // whole game do-while loop
        do {
            // user input
            System.out.print("Enter your guess: ");
            int num = input.nextInt();
            if (num > rand) {
                System.out.println("User Guessed too High!");
            }
        else if (num < rand) {
            System.out.println("User Guessed too low!");

        } else {
            userWon = true;
            System.out.println("You win!!");
            System.out.println();
                playerWins++;
        } // end user guess section

            // logic for cpu guessing **********************************
                    for (int i = 0; i < 5; i++) {
                        int cpuGuess = cpu.nextInt(100) + 1;
                        if (cpuGuess == rand) {
                            cpuWon = true;
                            System.out.println("CPU guessed: " + cpuGuess);
                            System.out.println("CPU Won!");
                            System.out.println();
                            cpuWins++;
                            break;
                        }
                        else {
                            System.out.println("CPU guessed: " + cpuGuess + "..Incorrect");
                        }
                    } // end for loop cpu guess



        }while (!userWon && !cpuWon);
    }


     public static void comp(int rand) {
         Random cpu = new Random();
         boolean cpuWon = false;
         boolean userWon = false;
         do {
             System.out.print("Enter your guess: ");
             int num = input.nextInt();

             if (num > rand) {
                 System.out.println("User Guessed too High!");
             }
             else if (num < rand) {
                 System.out.println("User Guessed too low");
             } else {
                 userWon = true;
                 System.out.println("You win!!");
                 System.out.println();
                 playerWins++;

             }
             for (int i = 0; i < 10; i++) {
                 int cpuGuess = cpu.nextInt(100) + 1;
                 System.out.println("CPU guessed: " + cpuGuess);
                 if (cpuGuess == rand) {
                     cpuWon = true;
                     System.out.println("CPU Won!");
                     System.out.println();
                     cpuWins++;
                     break;
                 }
                 else {
                     System.out.println("CPU guessed: " + cpuGuess + "..Incorrect");
                 }
             }
         }while (!userWon && !cpuWon);
        }

        public static void pro(int rand){
            Random cpu = new Random();
            boolean cpuWon = false;
            boolean userWon = false;
            do {
                System.out.print("Enter your guess: ");
                int num = input.nextInt();

                if (num > rand) {
                    System.out.println("User Guessed too High!");
                }
                else if (num < rand) {
                    System.out.println("User Guessed too low");
                } else {
                    System.out.println("You win!!");
                    userWon = true;
                    System.out.println();
                    playerWins++;
                }
                for (int i = 0; i < 20; i++) {
                    int cpuGuess = cpu.nextInt(100) + 1;
                    if (cpuGuess == rand) {
                        cpuWon = true;
                        System.out.println("CPU Won!");
                        System.out.println();
                        cpuWins++;
                        break;
                    }
                    else {
                        System.out.println("CPU guessed: " + cpuGuess + "..Incorrect");
                    }
                }
            }while (!userWon && !cpuWon);

    }
}



