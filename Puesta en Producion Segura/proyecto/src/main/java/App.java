
public class App {
    public static void main(String[] args) {
        Greeting greeting = new Greeting();
        Farewell farewell = new Farewell();

        System.out.println(greeting.getMessage());
        System.out.println(farewell.getMessage());
    }
}
