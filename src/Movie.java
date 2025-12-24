public class Movie {
    String name;
    String genre;

    Movie(String name, String genre) {
        this.name = name;
        this.genre = genre;
    }
void play(){
        System.out.println("Now Playing = " + name);
    }
}
