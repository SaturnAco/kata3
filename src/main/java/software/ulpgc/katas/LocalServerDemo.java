package software.ulpgc.katas;

import com.google.gson.JsonParseException;
import com.sun.net.httpserver.HttpServer;
import software.ulpgc.katas.adapters.ErrorMessages;
import software.ulpgc.katas.adapters.JsonRandomUserReader;
import software.ulpgc.katas.domain.model.User;
import software.ulpgc.katas.domain.model.UserSummarizer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LocalServerDemo {
    public static void main(String[] args) throws IOException, InterruptedException {
        HttpServer server = HttpServer.create(new InetSocketAddress("localhost", 0), 0);
        ExecutorService executor = Executors.newCachedThreadPool();
        server.setExecutor(executor);
        String base = "http://localhost:" + server.getAddress().getPort();

        respond(server, "/photo", 200, "photo");
        respond(server, "/ok", 200, "{\"results\":[" + user("Luis", "male", base) + ","
                + user("Ana", "female", base) + "]}");
        respond(server, "/error", 500, "");
        respond(server, "/invalid", 200, "esto no es json");
        server.createContext("/slow", exchange -> {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException ignored) {
            }
            exchange.close();
        });
        server.start();

        check(base + "/ok");
        check(base + "/error");
        check(base + "/invalid");
        check(base + "/slow");
        check("http://localhost:1/");

        server.stop(0);
        executor.shutdownNow();
    }

    private static String user(String name, String gender, String base) {
        return "{\"gender\":\"" + gender + "\",\"name\":{\"first\":\"" + name + "\",\"last\":\"Test\"},"
                + "\"dob\":{\"date\":\"2000-01-01T00:00:00Z\"},"
                + "\"picture\":{\"large\":\"" + base + "/photo\"}}";
    }

    private static void respond(HttpServer server, String path, int status, String body) {
        server.createContext(path, exchange -> {
            byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(status, bytes.length == 0 ? -1 : bytes.length);
            exchange.getResponseBody().write(bytes);
            exchange.close();
        });
    }

    private static void check(String url) throws InterruptedException {
        try {
            List<User> users = new JsonRandomUserReader(URI.create(url), Duration.ofSeconds(1)).read();
            System.out.println(UserSummarizer.summarize(users));
        } catch (IOException | JsonParseException e) {
            System.out.println(ErrorMessages.of(e));
        }
    }
}
