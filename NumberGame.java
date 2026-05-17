import java.util.Scanner;
import java.util.Random;
public class NumberGame {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
				Random random=new Random();
				int totalscore=0;
				int round=1;
				System.out.println("=====================NUMBER GAME========================");
				while(true) {
					int secretnumber=random.nextInt(100+1);
					int maxattempts=7;
					boolean guesscorrectly=false;
					System.out.println("\nROUND:"+round);
					System.out.println("Guess a Number between 1 and 100");
					System.out.println("Maximum Attempts:"+maxattempts);
					for(int attempts=1;attempts<=maxattempts;attempts++)
					{ 
						System.out.println("\nEnter your guess Number :");
					  int guess=sc.nextInt();
					  if(guess==secretnumber) {
						  System.out.println("correct! You guessed the number.");
						  guesscorrectly=true;
						  int score=(maxattempts-attempts+1*10);
						  totalscore +=score;
						  System.out.println("Attempts used :"+attempts);
						  System.out.println("Round score:"+score);
						  break;					  
					  }
					  else if(guess>secretnumber) {
						  System.out.println("Too High! Try a Smaller Number.");
					  }
					  else {
						  System.out.println("Too Low! Try a Bigger Number.");
					  }
					  System.out.println("\nRemaining Attempts:"+(maxattempts-attempts));
					  
					}
					
					if(!guesscorrectly) {
						System.out.println("\nGOME OVER!");
						System.out.println("Correct Number is :"+secretnumber);
					}
					System.out.println("\n Total Score:"+totalscore);
					System.out.println("\nDo You Want to Play again?(yes/no):");
					String choice=sc.next();
					if(!choice.equalsIgnoreCase("yes")) {
						break;
					}
					round++;
					
				}
				System.out.println(" THANk YOU FOR PLAYING!");
				System.out.println("Final Score:"+totalscore);
				sc.close();
		

	}

}
