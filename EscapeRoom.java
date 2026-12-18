/*
1.4.1 Charu and Mehek's Escape Room Code!!
- Problem 1: Escape Room
- 
- V1.0
- 10/10/2019
- Copyright(c) 2019 PLTW to present. All rights reserved
*/
import java.util.Scanner;

/**
- Create an escape room game where the player must navigate
- to the other side of the screen in the fewest steps, while
- avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{

      // describe the game with brief welcome message
      // determine the size (length and width) a player must move to stay within the grid markings
      // Allow game commands:
       
      //    right, left, up, down: if you try to go off grid or bump into wall, score decreases
      //    jump over 1 space: you cannot jump over walls
      //    if you land on a trap, spring a trap to increase score: you must first check if there is a trap, if none exists, penalty
      //    pick up prize: score increases, if there is no prize, penalty
      //    help: display all possible commands
      //    end: reach the far right wall, score increase, game ends, if game ended without reaching far right wall, penalty
      //    replay: shows number of player steps and resets the board, you or another player can play the same board
      // Note that you must adjust the score with any method that returns a score
      // Optional: create a custom image for your player use the file player.png on disk
    
      /**** provided code:
      // set up the game
      boolean play = true;
      while (play)
      {
        // get user input and call game methods to play 
        play = false;
      }
      */

  public static void main(String[] args) 
  {      
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
    
    GameGUI game = new GameGUI();
    game.createBoard();

    // size of move
    int m = 60; 
    // individual player moves
    int px = 0;
    int py = 0;
    
    int score = 0;

    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
    "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
    "pickup", "p", "quit", "q", "replay", "help", "?"};
  
    // set up game
    boolean play = true;
    while (play)
    {
      /* TODO: get all the commands working */
  //move commands: moves player in a direction based on input
      String move = UserInput.getLine();
      boolean moved = false;

      if (move.equals("right") || move.equals("r")) { // moves score and player position to the right
        game.movePlayer(m, 0);
        game.isTrap(m, 0);
        px += m;
        moved = true;
      } 
      else if (move.equals("left") || move.equals("l")) { // moves score and player position to the left
        game.movePlayer(-m, 0);
        game.isTrap(-m, 0);
        px -= m;
        moved = true;
      }
      else if (move.equals("up") || move.equals("u")) { // moves score and player position up
        game.movePlayer(0, -m);
        game.isTrap(0, -m);
        moved = true;
      }
      else if (move.equals("down") || move.equals("d")) { // moves score and player position down
        game.movePlayer(0, m);
        game.isTrap(0, m);
        moved = true;
      }
      else if (move.equals("jump") || move.equals("jr")) { // moves score and player position to the right by 2 spaces
        game.movePlayer(2*m, 0);
        game.isTrap(2*m, 0);
        px += 2*m;
        moved = true;
      }
      else if (move.equals("jumpleft") || move.equals("jl")) { // moves score and player position to the left by 2 spaces
        game.movePlayer(-2*m, 0);
        game.isTrap(-2*m, 0);
        px -= 2*m;
        moved = true;
      }
      else if (move.equals("jumpup") || move.equals("ju")) { // moves score and player position up by 2 spaces
        game.movePlayer(0, -2*m);
        game.isTrap(0, -2*m);
        moved = true;
      }
      else if (move.equals("jumpdown") || move.equals("jd")) { // moves score and player position down by 2 spaces
        game.movePlayer(0, 2*m);
        game.isTrap(0, 2*m);
        moved = true;
      }
      else if (move.equals("pickup") || move.equals("p")) { // picks up prize if player is on a prize space, increases score by 2, decreases score by 1 if no prize
        int prize = game.pickupPrize();
        if (prize > 0) {
          score += 2;
        } else {
          score -= 1;
        }
        if (score < 0) {
          score = 0;
        }
        System.out.println("score=" + score);
      }
      else if (move.equals("trap") || move.equals("t")) { // springs trap if player is on a trap space, increases score by 1, decreases score by 1 if no trap
        int trap = game.springTrap(px, py);
        if (trap > 0) {
          score += trap;
        }
        else {
          score -= 1;
        }
        if (score < 0) {
          score = 0;
        }
        System.out.println("score=" + score);
      }
      else if (move.equals("help") || move.equals("?")) { // displays all valid commands
        System.out.println("Valid commands: " + java.util.Arrays.toString(validCommands));
      }
      else if (move.equals("quit") || move.equals("q")) { // ends the game
        play = false;
      }

      if (moved) { // if the player moved, increase score by 1, decrease score by 1 if score is less than 0
        score ++;
        if (score < 0) { // if score is less than 0, set score to 0
          score = 0;
        }
        System.out.println("score=" + score);

        // 8 spaces * 60px per space = 480 pix
        if (px >= 480) { // if player reaches the far right side of the grid, end the game and ask if they want to replay or end
          System.out.println("You reached the far right side! Game Over.");
          System.out.println("Type 'replay' to play again or 'end' to quit:");
          String choice = UserInput.getLine();

          if (choice.equals("replay")) { // if player chooses to replay, reset score and player position, create a new board, and display score
            game.replay();
            score = 0;
            px = 0; // reset player position
            py = 0;
            if (score < 0) { // if score is less than 0, set score to 0
              score = 0;
          }
          game.createBoard(); // create a new board
          System.out.println("score=" + score); // display score

          }
          else if (choice.equals("end")) { // if player chooses to end, set play to false to exit the loop and end the game
            play = false;
          } 
          else { // if player enters an invalid command, set play to false to exit the loop and end the game
            play = false;
          }
        }
      }
    }
    if (score < 0) { // if score is less than 0, set score to 0
      score = 0;
    }

    in.close();
    score += game.endGame();

    System.out.println("score=" + score); // display final score
    System.out.println("steps=" + game.getSteps()); // display number of steps taken
  }
}
