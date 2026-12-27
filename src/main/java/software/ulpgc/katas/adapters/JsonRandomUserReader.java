package software.ulpgc.katas.adapters;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import software.ulpgc.katas.domain.model.Gender;
import software.ulpgc.katas.domain.model.User;
import software.ulpgc.katas.ports.UserReader;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class JsonRandomUserReader implements UserReader {
    @Override
    public List<User> read() {
        try {
            return readFrom(URI.create("https://randomuser.me/api?results=20&nat=us,gb"));
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private List<User> readFrom(URI uri) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder().GET().uri(uri).build();
        try (HttpClient client = HttpClient.newHttpClient()) {
            return readFrom(client.send(request, HttpResponse.BodyHandlers.ofString()).body());
        }
    }

    private List<User> readFrom(String json) throws IOException {
        List<User> list = new ArrayList<>();
        for (JsonElement item : new Gson().fromJson(json, JsonObject.class).get("results").getAsJsonArray()) {
            list.add(readFrom(new Gson().fromJson(item, UserDto.class)));
        }
        return list;
    }

    private User readFrom(UserDto dto) throws IOException {
        return new User(
                dto.name.first + " " + dto.name.last,
                Gender.valueOf(dto.gender),
                Instant.parse(dto.dob.date),
                photoIn(dto.picture.large));
    }

    private User.Photo photoIn(String url) throws IOException {
        try (InputStream is = URI.create(url).toURL().openStream()) {
            return new User.Photo(is.readAllBytes());
        }
    }
}
