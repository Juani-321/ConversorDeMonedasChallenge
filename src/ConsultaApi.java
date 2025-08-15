import com.google.gson.Gson;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaApi {
    private static final String API_KEY = "3c349583063ba325c19b4e83";
    private static final String API_URL = "https://v6.exchangerate-api.com/v6/";

    public ApiResponse buscarTasasDeCambio(String monedaBase) {
        URI direccion = URI.create(API_URL + API_KEY + "/latest/" + monedaBase);

        // Cliente para hacer la solicitud HTTP
        HttpClient client = HttpClient.newHttpClient();
        // La solicitud en sí
        HttpRequest request = HttpRequest.newBuilder()
                .uri(direccion)
                .build();

        try {
            // Enviamos la solicitud y obtenemos la respuesta
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            // Usamos Gson para convertir el JSON de la respuesta a nuestro objeto ApiResponse
            return new Gson().fromJson(response.body(), ApiResponse.class);

        } catch (Exception e) {
            // Manejo de errores en caso de que la solicitud falle
            throw new RuntimeException("Error al consultar la API: " + e.getMessage());
        }
    }
}
