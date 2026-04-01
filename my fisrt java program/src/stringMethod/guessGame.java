package stringMethod;

import java.util.Scanner;

public class guessGame {
    int random;
    guessGame(){
        random = (int) Math.ceil(Math.random()*100);
    }

    int guess(int guessNumber){
        return guessNumber - random;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        guessGame game = new guessGame();
        System.out.println("welcome the guessing game choose to the 1 to 100 number ");
        int guess;
        int result;
        do{
            System.out.println("guess the number");
            guess = sc.nextInt();
            result = game.guess(guess);
            if(result == 0){
                System.out.println("congratulation you win the game");
            } else if (result<0) {
                System.out.println("guess the higher number");
            }else{
                System.out.println("guess the lower number ");
            }
        }while (result != 0);
    }
}
