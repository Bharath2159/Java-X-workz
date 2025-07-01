class VideoGames {
    static String name;
    static String login;
    static String userName;
    static String password;
    static int overs;
    static String mb;
    static String ratings;
    static String genre;
    static String developer;
    static String version;
    static String releaseDate;
    static String platform;
    static String language;
    static boolean multiplayerSupport;
    static String price;
    static int downloads;

    public static void main(String vg[]) {
        System.out.println("App name is: " + name);
        name = "cricket";
        System.out.println("App name is: " + name);

        System.out.println("Login: " + login);
        login = "login to play";
        System.out.println("Login: " + login);

        System.out.println("User name: " + userName);
        userName = "ABC";
        System.out.println("User name: " + userName);

        System.out.println("Password: " + password);
        password = "abc123";
        System.out.println("Password: " + password);

        System.out.println("Number of overs: " + overs);
        overs = 10;
        System.out.println("Number of overs: " + overs);

        System.out.println("Required data to download is: " + mb);
        mb = "100mb";
        System.out.println("Required data to download is: " + mb);

        System.out.println("Ratings: " + ratings);
        ratings = "4.6";
        System.out.println("Ratings: " + ratings);

        System.out.println("Genre: " + genre);
        genre = "Sports";
        System.out.println("Genre: " + genre);

        System.out.println("Developer: " + developer);
        developer = "ABC Studios";
        System.out.println("Developer: " + developer);

        System.out.println("Version: " + version);
        version = "v2.1.3";
        System.out.println("Version: " + version);

        System.out.println("Release Date: " + releaseDate);
        releaseDate = "10-Mar-2023";
        System.out.println("Release Date: " + releaseDate);

        System.out.println("Platform: " + platform);
        platform = "Android, iOS";
        System.out.println("Platform: " + platform);

        System.out.println("Language: " + language);
        language = "English";
        System.out.println("Language: " + language);

        System.out.println("Multiplayer Support: " + multiplayerSupport);
        multiplayerSupport = true;
        System.out.println("Multiplayer Support: " + (multiplayerSupport ? "Yes" : "No"));

        System.out.println("Price: " + price);
        price = "Free";
        System.out.println("Price: " + price);

        System.out.println("Total Downloads: " + downloads);
        downloads = 5000000;
        System.out.println("Total Downloads: " + downloads);
    }
}
