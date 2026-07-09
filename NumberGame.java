import java.util.*;
 
class Game{

    public int generateRandom(){
        Random random = new Random();
        int rdm = random.nextInt(100)+1;
        return rdm;
    }

    public void playGame(int rdm , Scanner sc ){
        int number;
        int count = 0;
       do{
        System.out.println("Enter your guess (1-100):");
        number = sc.nextInt();

        if(number > 0  && number <= 100){
        count+=1;

        if(number == rdm){
			System.out.println("Excellent! You found the correct number. ");
        }
		else if(number > rdm){
			System.out.println("Too high! Try a smaller number.");
		}else{
			System.out.println("Too low! Try a greater number.");
		}
        }else{
            System.out.println("Enter number between 1 to 100");
        }
		}while(number != rdm);
        System.out.println("you guessed the number in " + count + " attempt");
    }

    public char playAgain(Scanner sc){
        char choice;
        
        System.out.println("Would you like to play again? (Y/N):");
        choice = sc.next().charAt(0);

        return choice;
    }
}
class NumberGame{
    public static void main(String args[]){
        
        Scanner sc = new Scanner(System.in);
    
        Game game = new Game();

        char choice;
    
        do{
        int rdm = game.generateRandom();

        game.playGame(rdm , sc);

        choice = game.playAgain(sc);

        }while(choice == 'Y' || choice == 'y');

        System.out.println("Thank you for playing!\n" + "Have a great day.");
    
    }
}