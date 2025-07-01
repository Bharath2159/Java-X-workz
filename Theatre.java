class Theatre {
    static String theatreOne;
    static int theatreId;
    static String movieOne;
    static String movieTwo;
    static String movieThree;
    static String movieAddress;
    static String owner;

    public static void main(String the[]) {

        System.out.println("Theatre name is: " + theatreOne);
        theatreOne = "Prasanna";
        System.out.println("Theatre name is: " + theatreOne);

        System.out.println("Theatre number: " + theatreId);
        theatreId = 87;
        System.out.println("Theatre number: " + theatreId);

        System.out.println("Currently running movie is: " + movieOne);
        movieOne = "KGF";
        System.out.println("Currently running movie is: " + movieOne);

        System.out.println("Upcoming movie to be released will be: " + movieTwo);
        movieTwo = "Yuvaratna";
        System.out.println("Upcoming movie to be released will be: " + movieTwo);

        System.out.println("Movie removed from the theatre is: " + movieThree);
        movieThree = "Bahubali";
        System.out.println("Movie removed from the theatre is: " + movieThree);

        System.out.println("Theatre located near: " + movieAddress);
        movieAddress = "Magadi Road, Bengaluru";
        System.out.println("Theatre located near: " + movieAddress);

        System.out.println("Theatre belongs to: " + owner);
        owner = "ABC";
        System.out.println("Theatre belongs to: " + owner);
    }
}
