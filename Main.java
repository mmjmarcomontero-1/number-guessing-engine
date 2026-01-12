import java.util.Scanner;
import java.util.Random;

    public class Main{
        public static void main(String[] args){

            
            Scanner o = new Scanner(System.in);
            Random r = new Random();
            int randNum = r.nextInt(10)+1;

            Game g = new Game(randNum);
            int number;
            boolean valid = false;

            while(!valid){

            System.out.println("Try to guess the secret number between 1 and 10 (no 0 included)");
            number = o.nextInt();

            States st  = g.returnValue(number);

            switch(st){

                case States.Correct:System.out.println("🎉🎉Congratulation,you won the game🥂🥂🎉🎉");
                valid = true;
                break;

                case States.Very_Close:System.out.println("Very close🔥🔥🔥🔥");
                break;

                case States.Close: System.out.println("Close🔥");
                break;

                case States.Far: System.out.println("You're far😭");
                break;

                default: System.out.println("You're far😭");
                break;

            }




                    }    
                }
            }