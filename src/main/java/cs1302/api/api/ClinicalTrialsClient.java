package cs1302.api.api;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

/**
 * Communicates with the ClinicalTrials API.
 */
public class ClinicalTrialsClient {

    private static final String ENDPOINT =
        "https://clinicaltrials.gov/api/v2/studies";

    private static final HttpClient HTTP_CLIENT =
        HttpClient.newBuilder()
            .version(HttpClient.Version.HTTP_2)
            .followRedirects(HttpClient.Redirect.NORMAL)
            .build();

    /**
     * Constructs a ClinicalTrialsClient.
     */
    public ClinicalTrialsClient() {

    }

    /**
     * Searches the ClinicalTrials API.
     *
     * @param condition search term
     * @return JSON response
     * @throws IOException if an I/O error occurs
     * @throws InterrruptedException if interrupted
     */
    public static String search(String condition)
            throws IOException, InterruptedException {

        String url = String.format(
            "%s?query.cond=%s&pageSize=1",
            ENDPOINT,
            URLEncoder.encode(condition, StandardCharsets.UTF_8)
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
