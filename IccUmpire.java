class IccUmpire{
	static	String 	noOne="Marais Erasmus";
	static String noTwo="Richard Kettleborough";
	static String noThree="Richard Illingworth";
	static String noFour="Kumar Dharmasena";
	static String noFive="Aleem Dar";
	static String noSix="Simon Taufel";
	static String noEight="Billy Bowden";
	
public static void main(String icc[]){
	String noSeven="Michael Gough";
	String noNine="Steve Bucknor";
	String noTen="David Shepherd";
	
	String iccTopTenUmpires[]={noOne,noTwo,noThree,noFour,noFive,noSix,noSeven,noEight,noNine,noTen};
	
	System.out.println("Top Ten Umpires in ICC");
	for(String iccTop:iccTopTenUmpires){
		System.out.println(iccTop);
		
	}
	
}
}