package software.ulpgc.katas.adapters;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import software.ulpgc.katas.domain.model.Gender;
import software.ulpgc.katas.domain.model.User;
import software.ulpgc.katas.ports.UserReader;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class JsonRandomUserReader implements UserReader {
    private final URI uri;
    private final Duration timeout;

    public JsonRandomUserReader(URI uri, Duration timeout) {
        this.uri = uri;
        this.timeout = timeout;
    }

    @Override
    public List<User> read() throws IOException, InterruptedException {
        try (HttpClient client = HttpClient.newBuilder().connectTimeout(timeout).build()) {
            String json = new String(get(client, uri), StandardCharsets.UTF_8);
            List<User> users = new ArrayList<>();
            for (UserDto dto : parse(json)) {
                users.add(toUser(client, dto));
            }
            return users;
        }
    }

    private byte[] get(HttpClient client, URI uri) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder(uri).GET().timeout(timeout).build();
        HttpResponse<byte[]> response = client.send(request, HttpResponse.BodyHandlers.ofByteArray());
        if (response.statusCode() != 200) {
            throw new IOException("Error HTTP " + response.statusCode());
        }
        return response.body();
    }

    private List<UserDto> parse(String json) {
        JsonObject root = new Gson().fromJson(json, JsonObject.class);
        if (root == null || !root.has("results")) {
            throw new JsonParseException("falta el campo results");
        }
        List<UserDto> list = new ArrayList<>();
        for (JsonElement item : root.getAsJsonArray("results")) {
            list.add(new Gson().fromJson(item, UserDto.class));
        }
        return list;
    }

    private User toUser(HttpClient client, UserDto dto) throws IOException, InterruptedException {
        if (dto.name == null || dto.gender == null || dto.dob == null || dto.picture == null) {
            throw new JsonParseException("faltan campos del usuario");
        }
        return new User(
                dto.name.first + " " + dto.name.last,
                Gender.valueOf(dto.gender),
                Instant.parse(dto.dob.date),
                new User.Photo(get(client, URI.create(dto.picture.large))));
    }
}