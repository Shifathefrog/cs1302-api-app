package cs1302.api.api;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

/**
 * Communicates with the OpenFDA API.
 */
public class OpenFDAClient {

    private static final String ENDPOINT =
        "https://api.fda.gov/drug/event.json";

    private static final HttpClient HTTP_CLIENT =
        HttpClient.newBuilder()
            .version(HttpClient.Version.HTTP_2)
            .followRedirects(HttpClient.Redirect.NORMAL)
            .build();

    /**
     * Constructs an OpenFDAClient.
     */
    public OpenFDAClient() {

    }

    /**
     * Searches OpenFDA using a drug name.
     *
     * @param drug search term
     * @return JSON response
     * @throws IOException if an I/O error occurs
     * @throws InterruptedException if interrupted
     */
    public static String search(String drug)
            throws IOException, InterruptedException {

        String url = String.format(
            "%s?search=patient.drug.medicinalproduct:%s&limit=1",
            ENDPOINT,
            URLEncoder.encode(drug, StandardCharsets.UTF_8)
        );

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .build();

        HttpResponse<String> response =
            HTTP_CLIENT.send(
                request,
                HttpResponse.BodyHandlers.ofString()
            );

        return response.body();
    }

}
