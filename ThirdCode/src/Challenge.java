public class Challenge {
    public static void main(String[] args) {

        boolean gameOver = true;
        int score = 800;
        int levelCompleted = 5;
        int bonus = 100;

        int finalScore = score;

        if (gameOver){
            finalScore += (levelCompleted * bonus);
            finalScore += 1000;
            System.out.println("You're final score was: " + finalScore);
        }

/*      boolean newgameOver = true;
        int newscore = 10000;
        int newlevelCompleted = 8;
        int newbonus = 200;

        int newfinalScore = newscore;

        if (newgameOver){
            newfinalScore += (newlevelCompleted * newbonus);
            System.out.println("You're final score was: " + newfinalScore);
        }
*/

        gameOver = true;
        score = 10000;
        levelCompleted = 8;
        bonus = 200;

        finalScore = score;

        if (gameOver){
            finalScore += (levelCompleted * bonus);
            System.out.println("You're final score was: " + finalScore);
        }
    }
}