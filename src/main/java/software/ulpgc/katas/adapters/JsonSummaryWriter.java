package software.ulpgc.katas.adapters;

import com.google.gson.GsonBuilder;
import software.ulpgc.katas.domain.model.UsersSummary;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class JsonSummaryWriter {
    private final File file;

    public JsonSummaryWriter(File file) {
        this.file = file;
    }

    public void write(UsersSummary summary) throws IOException {
        String json = new GsonBuilder().setPrettyPrinting().create().toJson(summary);
        Files.writeString(file.toPath(), json, StandardCharsets.UTF_8);
    }
}
