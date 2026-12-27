package software.ulpgc.katas.adapters;

import com.google.gson.JsonParseException;

import java.net.ConnectException;
import java.net.http.HttpTimeoutException;

public class ErrorMessages {
    public static String of(Exception e) {
        if (e instanceof HttpTimeoutException) return "Tiempo de espera agotado";
        if (e instanceof ConnectException) return "Fallo de conexión";
        if (e instanceof JsonParseException) return "Respuesta JSON inválida: " + e.getMessage();
        return "Error: " + e.getMessage();
    }
}
