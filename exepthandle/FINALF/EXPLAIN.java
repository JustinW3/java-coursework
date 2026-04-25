/*

        To make the board of asterisks, I started by placing a field of asterisks, and then populated the
    subsequent array with random numbers. The sum calculated just took the generated random numbers before
    any execution was made and output the total value. I couldnt quite implement the logic for the capturing
    of the player scores, i started to build and initialize the cpu and user scores. Once i got to the portion
    where the scores needed to be taken from the board and used as numbers to put towards a sum i got lost. I
    tried to set a separate placeholder for each player using a player symbol and then assigning a number from the
    board to that symbol attached to the player, i think i was overthinking it.

        Updating the board information was quite easy, and just passed through some calculated values, like
    subtraction of empty cells from the randomized sum to get sums remaining etc, this portion was just
    a statistic placeholder. I couldnt really get the logic for the bonus and the way i structured the program
    didnt allow for me to end the program at 100, mainly because i didnt format the program thinking about that
     part of the program in the first place.

        This program was the most mind-numbing assignment I have put together. The most difficult part about this
    program was setting up the logic. For example, getting CPU1 and CPU2 to ignore the taken spaces and
    then adhere to the rules of the game by following what order they had to take spaces. To get around this for CPU2,
    I had to mark where the existing spaces were taken, and then find where the closest relative position was to cPU2.
    One thing i enjoyed was probably just the feeling of creating a game with a bit more complicated logic than
    if-then statements.



 */