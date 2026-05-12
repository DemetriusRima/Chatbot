import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Map;

///API: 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
public class FAQChatBotServer {
    private static final Map<String, String> faq = new HashMap<>();

    public static void main(String[] args) throws Exception {
        faq.put("hours", "Our dealership is open Monday to Saturday from 8 AM to 10 PM.");
        faq.put("location", "We are located at 323 Dr Martin Luther King Jr Blvd, Newark, NJ.");
        faq.put("contact", "Call our sales team at (201)332-4538 or email demetrius.rima@gmail.com.");

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/chat", new ChatHandler());
        server.setExecutor(null);

        System.out.println("FAQ chatbot server running at http://localhost:8080/chat");
        server.start();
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

            exchange.sendResponseHeaders(200, response.getBytes().length);
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }

        private String getBotResponse(String input) {
            for (String key : faq.keySet()) {
                if (input.contains(key)) {
                    return faq.get(key);
                }
            }
            return "Sorry, currently the chatbox is still under development. apologies for the inconvience.";
        }
    }
}
