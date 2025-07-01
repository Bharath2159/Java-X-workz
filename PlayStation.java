class PlayStation{
    static String games[] = {"Carrom", "Chess", "Ludo", "Table Tennis", "Snooker","Scrabble", "Uno", "Darts", "Cards", "Dominoes"};

    public static void main(String args[]) {
        
        System.out.println(games[0] + " " + games[1] + " " + games[2] + " " +games[3] + " " + games[4] + " " + games[5] + " " +games[6] + " " + games[7] + " " + games[8] + " " +games[9]);
		for(String game:games){
			
			System.out.println(game);
		}
   }
}
