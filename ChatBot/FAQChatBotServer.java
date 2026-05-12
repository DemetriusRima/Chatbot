import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class FAQChatBotServer {

    private static final Map<String, String> faq = new HashMap<>();

    public static void main(String[] args) throws Exception {

        faq.put("hours", "Our dealership is open Monday to Saturday from 8 AM to 10 PM."); 
        faq.put("inventory", "We have a wide range of vehicles including sedans, SUVs, and trucks. Visit our website for the latest inventory.");
        faq.put("contact", "Call our sales team at (201)332-4538.");
        faq.put("location", "We are located at 323 Dr Martin Luther King Jr Blvd, Newark, NJ.");       
        faq.put("services", "We offer sales, financing, and maintenance services for all our vehicles.");      
        faq.put("loan", "We offer competitive financing options. Please contact us for more details.");
        faq.put("test drive", "You can schedule a test drive by contacting our sales team or visiting our website.");
        faq.put("warranty", "All our vehicles come with a standard warranty. Please contact us for specific details on coverage.");
        faq.put("trade-in", "We offer trade-in options for your current vehicle. Contact us for an appraisal.");
        faq.put("maintenance", "Our service department is open Monday to Saturday from 8 AM to 6 PM. We offer a range of maintenance services including oil changes, tire rotations, and brake service.");

        HttpServer server = HttpServer.create(new InetSocketAddress(3000), 0);

        // Homepage
        server.createContext("/", new HomeHandler());

        // Chat API
        server.createContext("/chat", new ChatHandler());

        server.setExecutor(null);

        System.out.println("Server running at http://localhost:3000");

        server.start();
    }

    // HTML PAGE HANDLER
    static class HomeHandler implements HttpHandler {

        @Override
        public void handle(HttpExchange exchange) throws IOException {

            File file = new File("index.html");

            byte[] htmlBytes = Files.readAllBytes(Paths.get(file.getPath()));

            exchange.getResponseHeaders().set("Content-Type", "text/html");

            exchange.sendResponseHeaders(200, htmlBytes.length);

            OutputStream os = exchange.getResponseBody();

            os.write(htmlBytes);

            os.close();
        }
    }

    static class ChatHandler implements HttpHandler {

        @Override
        public void handle(HttpExchange exchange) throws IOException {

            String query = exchange.getRequestURI().getQuery();

            String message = "";

            if (query != null && query.startsWith("msg=")) {
                message = query.substring(4).toLowerCase();
            }

            String response = getBotResponse(message);

            exchange.getResponseHeaders().set("Content-Type", "text/plain");

            exchange.sendResponseHeaders(200, response.getBytes().length);

            OutputStream os = exchange.getResponseBody();

            os.write(response.getBytes());

            os.close();
        }

        private String getBotResponse(String input) {

            input = input.toLowerCase().trim();
            input = input.replaceAll("[^a-z0-9 ]", " ");

            if (input.contains("inventory") || input.contains("cars") || input.contains("vehicles")) {
                return faq.get("inventory");
            }

            if (input.contains("hours") || input.contains("open") || input.contains("time")) {
                return faq.get("hours");
            }

            if (input.contains("contact") || input.contains("phone") || input.contains("email")) {
                return faq.get("contact");
            }

            if (input.contains("location") || input.contains("where")) {
                return faq.get("location");
            }

            if (input.contains("finance") || input.contains("loan")) {
                return faq.get("loan");
            }

            if (input.contains("test drive")) {
                return faq.get("test drive");
            }

            if (input.contains("warranty")) {
                return faq.get("warranty");
            }

            if (input.contains("trade")) {
                return faq.get("trade-in");
            }

            if (input.contains("maintenance") || input.contains("service")) {
                return faq.get("maintenance");
            }

            return "800085/420/69/67/42";
        }
    }
}