import java.util.ArrayDeque;
import java.util.Deque;
public class App {

    public static void main(String[] args) throws Exception {
        Deque<String> historial = new ArrayDeque<>();

        historial.push("https://www.google.com/");
        historial.push("https://www.youtube.com/");
        historial.push("https://classroom.google.com/");

        historial.pop();

        System.out.println("Pagina actual: " + historial.peek());

        historial.push("https://www.utez.edu.mx/");

        System.out.println("Historial de navegacion: \n");
        for(String pagina : historial){
            System.out.println(pagina);
        }
    }
}