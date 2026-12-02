package cs1302.api;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import cs1302.api.api.OpenFDAClient;
import cs1302.api.model.fda.FDAResponse;

/**
 * Tests OpenFDA API functionality.
 */
public class OpenFDATest {

    private static final Gson GSON =
        new GsonBuilder()
            .setPrettyPrinting()
            .create();

    public static void main(String[] args) {

        try {

            String json =
                OpenFDAClient.search("aspirin");

            FDAResponse response =
                GSON.fromJson(
                    json,
                    FDAResponse.class
                );

            System.out.println(
                response.results[0]
                    .patient
                    .reaction[0]
                    .reactionmeddrapt
            );

            System.out.println(
                response.results[0]
                    .serious
            );

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}
