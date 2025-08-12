package integration;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import exception.InvalidZIPCodeException;
import model.Address;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class AddressIntegrationService {
    private static final String REGEX_ZIP = "^\\d{8}$";

    public Address getAdressFromZIPCode(String zipCode) throws InvalidZIPCodeException, IOException, InterruptedException {
        if(!isZipCodeValid(zipCode)){
            throw new InvalidZIPCodeException("Cep inválido: "+zipCode);
        }
        var url = "https://viacep.com.br/ws/"+ zipCode + "/json/";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());

        Gson gson = new GsonBuilder()
                .setFieldNamingPolicy(FieldNamingPolicy.IDENTITY)
                .create();

        return gson.fromJson(response.body(), Address.class);

    }

    private boolean isZipCodeValid(String zipCode){
        return zipCode != null && zipCode.matches(REGEX_ZIP);
    }
}
