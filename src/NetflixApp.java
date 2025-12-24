import java.util.ArrayList;
import java.util.Scanner;

public class NetflixApp {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Movie> movies = new ArrayList<>();

    public static void main(String[] args) {

        movies.add(new Movie("Jurassic Park", "Thriller"));
        movies.add(new Movie("Transformer", "Sci-Fi"));
        movies.add(new Movie("The Wolf Of The Wall Street", "Drama"));

        if (login()) {
            System.out.println("Login Successful");
            NetflixApp app = new NetflixApp();
            app.showMovies();
        } else {
            System.out.println("Login Failed");
        }
    }

    static boolean login() {
        String correctUsername = "admin";
        String correctPassword = "1234";

        System.out.println("\nWelcome To Netflix\n");

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (correctUsername.equals(username) && correctPassword.equals(password)) {
            return true;
        } else {
            return false;
        }
    }

    public void showMovies() {
        for (int i = 0; i < movies.size(); i++) {
            System.out.println((i + 1) + ". " + movies.get(i).name +
                    " (" + movies.get(i).genre + ")");
        }

        System.out.print("\nSelect movie number to play: ");
        int choice = sc.nextInt();

        if (choice >= 1 && choice <= movies.size()) {
            movies.get(choice - 1).play();
        } else {
            System.out.println("Invalid Choice");
        }
    }
}
