

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ApiService {
    private final String apiKey;
    private final String baseCurrency;

    public ApiService(String apiKey, String baseCurrency) {
        this.apiKey = apiKey;
        this.baseCurrency = baseCurrency;
    }

    public JsonObject obtenerTasas() throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://v6.exchangerate-api.com/v6/" + apiKey + "/latest/" + baseCurrency))
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();
        return json.getAsJsonObject("conversion_rates");
    }

    public String getBaseCurrency() {
        return baseCurrency;
    }
}

