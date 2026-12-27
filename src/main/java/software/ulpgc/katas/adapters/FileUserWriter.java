package software.ulpgc.katas.adapters;

import software.ulpgc.katas.domain.model.User;
import software.ulpgc.katas.ports.UserWriter;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class FileUserWriter implements UserWriter {
    private final File file;

    public FileUserWriter(File file) {
        this.file = file;
    }

    @Override
    public void write(User user) {
        try (OutputStream os = new FileOutputStream(new File(file, user.name() + ".jpg"))) {
            os.write(user.photo().data());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
