package software.ulpgc.katas;

import software.ulpgc.katas.adapters.FileUserWriter;
import software.ulpgc.katas.adapters.JsonRandomUserReader;
import software.ulpgc.katas.domain.model.User;

import java.io.File;

public class Main {
    public static void main(String[] args) {
        File folder = new File("users");
        folder.mkdirs();
        FileUserWriter writer = new FileUserWriter(folder);
        for (User user : new JsonRandomUserReader().read()) {
            writer.write(user);
        }
    }
}
