package software.ulpgc.katas;

import com.google.gson.JsonParseException;
import software.ulpgc.katas.adapters.ErrorMessages;
import software.ulpgc.katas.adapters.FileUserWriter;
import software.ulpgc.katas.adapters.JsonRandomUserReader;
import software.ulpgc.katas.adapters.JsonSummaryWriter;
import software.ulpgc.katas.domain.model.User;
import software.ulpgc.katas.domain.model.UserSummarizer;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.time.Duration;
import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        URI uri = URI.create("https://randomuser.me/api?results=20&nat=us,gb&seed=kata3");
        try {
            List<User> users = new JsonRandomUserReader(uri, Duration.ofSeconds(10)).read();
            File folder = new File("users");
            folder.mkdirs();
            FileUserWriter writer = new FileUserWriter(folder);
            for (User user : users) {
                writer.write(user);
            }
            new JsonSummaryWriter(new File("summary.json")).write(UserSummarizer.summarize(users));
            System.out.println("Usuarios: " + users.size());
        } catch (IOException | JsonParseException e) {
            System.err.println(ErrorMessages.of(e));
        }
    }
}