import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        HttpClient client = HttpClient.newHttpClient();
        int choice = 0;
        String fromValue = "";
        String toValue = "";
        Scanner scanner = new Scanner(System.in);
        String API_KEY = "null";
        while(true){
            System.out.println("*****************FROM****************");
            System.out.println("1) Dolar -> ...");
            System.out.println("2) Peso Mexicano -> ...");
            System.out.println("3) Peso Argentino -> ...");
            System.out.println("4) Peso Colombiano -> ...");
            System.out.println("5) Peso Chileno -> ...");
            System.out.println("6) Real Brasileño -> ...");
            System.out.println("7) Boliviano Boliviano -> ...");
            System.out.println("8) Quit");
            System.out.println("*************************************");
            choice = scanner.nextInt();
            fromValue = switch (choice) {
                case 1 -> "USD";
                case 2 -> "MXN";
                case 3 -> "ARS";
                case 4 -> "COP";
                case 5 -> "CLP";
                case 6 -> "BRL";
                case 7 -> "BOB";
                default -> fromValue;
            };

            System.out.println("******************TO*****************");
            System.out.println("1) " + fromValue + " -> Dolar");
            System.out.println("2) " + fromValue + " -> Peso Mexicano");
            System.out.println("3) " + fromValue + " -> Peso Argentino");
            System.out.println("4) " + fromValue + " -> Peso Colombiano");
            System.out.println("5) " + fromValue + " -> Peso Chileno");
            System.out.println("6) " + fromValue + " -> Real Brasileño");
            System.out.println("7) " + fromValue + " -> Boliviano Boliviano");
            System.out.println("*************************************");
            choice = scanner.nextInt();
            toValue = switch (choice) {
                case 1 -> "USD";
                case 2 -> "MXN";
                case 3 -> "ARS";
                case 4 -> "COP";
                case 5 -> "CLP";
                case 6 -> "BRL";
                case 7 -> "BOB";
                default -> toValue;
            };

            URI url = URI.create("https://v6.exchangerate-api.com/v6/" + API_KEY + "/pair/" + fromValue + "/" + toValue);
            HttpRequest request = HttpRequest.newBuilder().uri(url).GET().build();
            try{
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                Conversion conversion = new Gson().fromJson(response.body(), Conversion.class);
                System.out.println(conversion.conversion_rate());
            } catch (IOException | InterruptedException e) {
                System.out.println("Error en la api...");
            }
        }
    }
}