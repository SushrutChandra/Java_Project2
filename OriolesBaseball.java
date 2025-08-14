import java.util.Scanner;

public class OriolesBaseball {

	public static void main(String[] args) {
		
		// named constants for player names and jersey numbers
		final String player1Name = "Davis";
		final String player2Name = "Cobb";
		final String player3Name = "Iglesias";
		final String player4Name = "Givens";
		
		final int player1Jersey = 19;
		final int player2Jersey = 17;
		final int player3Jersey = 11;
		final int player4Jersey = 60;
		
		int optionNumber;
		int playerNum;
		String player;
		
		Scanner newscan = new Scanner(System.in);

		// Get option to run
		System.out.println("Type 1 to enter a number or 2 to enter a name:");
		optionNumber = newscan.nextInt();
		
		 // Option 1 processing
		 if ( optionNumber == 1 ) {
	         System.out.println("Enter player number:");
			 playerNum = newscan.nextInt();
			 newscan.nextLine();
			 
			 if (playerNum == player1Jersey || 
				 playerNum == player2Jersey ||	 				 
				 playerNum == player3Jersey ||	 
				 playerNum == player4Jersey) {
				 
				 System.out.println("Which player wears number " + playerNum + " on his jersey?");
				 player = newscan.next();
				 
				 if (((playerNum == player1Jersey) && (player.equals(player1Name))) || 
					 ((playerNum == player2Jersey) && (player.equals(player2Name))) ||
					 ((playerNum == player3Jersey) && (player.equals(player3Name))) ||
					 ((playerNum == player4Jersey) && (player.equals(player4Name)))) {
					 
					 System.out.println("Correct!");
				 }				 
				 else {
					 System.out.println("Incorrect!");
				 } 
			 }
			 else {
				 System.out.println("Invalid choice.");
			 }
		 }
		 // Option 2 processing
		 else {
	         System.out.println("Choose a name:");
			 player = newscan.next();
			 
			 if (player.equals(player1Name) || 
					 player.equals(player2Name) ||	 				 
					 player.equals(player3Name) ||	 
					 player.equals(player4Name)) {
				 
				 System.out.println("What number does " + player + " wear?");
				 playerNum = newscan.nextInt();
				 
				 if (((playerNum == player1Jersey) && (player.equals(player1Name))) || 
					 ((playerNum == player2Jersey) && (player.equals(player2Name))) ||
					 ((playerNum == player3Jersey) && (player.equals(player3Name))) ||
					 ((playerNum == player4Jersey) && (player.equals(player4Name)))) {
					 
					 System.out.println("Correct!");
				 }				 
				 else {
					 System.out.println("Incorrect!");
				 } 
			 }
			 else {
				 System.out.println("Invalid choice.");
			 }
		 }
	
		newscan.close();
	}
}
